package zendesk.support.request;

import a5.b;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import c5.a;
import com.squareup.picasso.q;
import com.squareup.picasso.u;
import com.squareup.picasso.y;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$dimen;
import e5.f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zendesk.support.PicassoTransformations;

/* JADX INFO: loaded from: classes2.dex */
class CellAttachmentLoadingUtil {
    private static final String LOG_TAG = "AttachmentLoadingUtil";
    private final ImageLoadingLogic imageLoadingLogic;
    private final ImageSizingLogic imageSizingLogic;

    static class ImageLoadingLogic {
        private static final int IMAGE_DOWNSCALE_FACTOR = 2;
        private final q picasso;

        private static class DefaultDisplayStrategy implements LoadingStrategy {
            private DefaultDisplayStrategy() {
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageLoadingLogic.LoadingStrategy
            public void load(ImageView imageView, ImageSizingLogic.ImageDimensions imageDimensions) {
            }
        }

        private static class DisplayImageFromLocalSource implements LoadingStrategy {
            private final u requestCreator;

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageLoadingLogic.LoadingStrategy
            public void load(ImageView imageView, ImageSizingLogic.ImageDimensions imageDimensions) {
                ImageLoadingLogic.loadImage(imageView, this.requestCreator.j().i(), imageDimensions, null);
            }

            private DisplayImageFromLocalSource(u uVar) {
                this.requestCreator = uVar;
            }
        }

        private static class DisplayImageFromWeb implements LoadingStrategy {
            final q picasso;
            final String thumbnailUrl;
            final String url;

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageLoadingLogic.LoadingStrategy
            public void load(final ImageView imageView, final ImageSizingLogic.ImageDimensions imageDimensions) {
                ImageLoadingLogic.loadImage(imageView, this.picasso.l(this.thumbnailUrl).l(PicassoTransformations.getBlurTransformation(imageView.getContext().getApplicationContext())), imageDimensions, new b() { // from class: zendesk.support.request.CellAttachmentLoadingUtil.ImageLoadingLogic.DisplayImageFromWeb.1
                    @Override // a5.b
                    public void onError(Exception exc) {
                        a.b("RequestActivity", "Unable to load thumbnail. Url: '%s'", DisplayImageFromWeb.this.thumbnailUrl, exc);
                        ImageView imageView2 = imageView;
                        DisplayImageFromWeb displayImageFromWeb = DisplayImageFromWeb.this;
                        ImageLoadingLogic.loadImage(imageView2, displayImageFromWeb.picasso.l(displayImageFromWeb.url).j(), imageDimensions, null);
                    }

                    @Override // a5.b
                    public void onSuccess() {
                        ImageView imageView2 = imageView;
                        DisplayImageFromWeb displayImageFromWeb = DisplayImageFromWeb.this;
                        ImageLoadingLogic.loadImage(imageView2, displayImageFromWeb.picasso.l(displayImageFromWeb.url).j(), imageDimensions, null);
                    }
                });
            }

            private DisplayImageFromWeb(q qVar, String str, String str2) {
                this.picasso = qVar;
                this.url = str;
                this.thumbnailUrl = str2;
            }
        }

        interface LoadingStrategy {
            void load(ImageView imageView, ImageSizingLogic.ImageDimensions imageDimensions);
        }

        ImageLoadingLogic(q qVar) {
            this.picasso = qVar;
        }

        private LoadingStrategy getLoadingStrategy(StateRequestAttachment stateRequestAttachment) {
            if (stateRequestAttachment.getLocalFile() != null && stateRequestAttachment.getLocalFile().exists() && stateRequestAttachment.getLocalFile().length() > 0) {
                return new DisplayImageFromLocalSource(this.picasso.k(stateRequestAttachment.getLocalFile()));
            }
            if (f.b(stateRequestAttachment.getLocalUri()) && Uri.parse(stateRequestAttachment.getLocalUri()) != null) {
                return new DisplayImageFromLocalSource(this.picasso.j(stateRequestAttachment.getParsedLocalUri()));
            }
            if (f.b(stateRequestAttachment.getUrl()) && f.b(stateRequestAttachment.getThumbnailUrl())) {
                return new DisplayImageFromWeb(this.picasso, stateRequestAttachment.getUrl(), stateRequestAttachment.getThumbnailUrl());
            }
            a.b("RequestActivity", "Can't load image. Id: %s", Long.valueOf(stateRequestAttachment.getId()));
            return new DefaultDisplayStrategy();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void loadImage(ImageView imageView, u uVar, ImageSizingLogic.ImageDimensions imageDimensions, b bVar) {
            uVar.l(PicassoTransformations.getRoundedTransformation(imageView.getContext().getResources().getDimensionPixelOffset(R$dimen.zs_request_attachment_corner_radius) / 2)).k(imageDimensions.getImageWidth() / 2, imageDimensions.getImageHeight() / 2).a().g(imageView, bVar);
        }

        void initImageView(ImageView imageView) {
            this.picasso.b(imageView);
            imageView.setImageResource(R$color.zs_color_transparent);
        }

        boolean isImageLoading(ImageView imageView, StateRequestAttachment stateRequestAttachment) {
            Object tag = imageView.getTag();
            return (tag instanceof StateRequestAttachment) && ((StateRequestAttachment) tag).getId() == stateRequestAttachment.getId();
        }

        void loadAttachment(ImageView imageView, StateRequestAttachment stateRequestAttachment, ImageSizingLogic.ImageDimensions imageDimensions) {
            getLoadingStrategy(stateRequestAttachment).load(imageView, imageDimensions);
        }

        void setImageViewLoading(ImageView imageView, StateRequestAttachment stateRequestAttachment) {
            imageView.setTag(stateRequestAttachment);
        }
    }

    static class ImageSizingLogic {
        private static final double ASPECT_RATIO = 1.7777777777777777d;
        private final Map<String, ImageDimensions> cachedDimensions = new HashMap();
        private final ImageDimensions maxSize;
        private final q picasso;

        private static class DefaultStrategy implements DimensionStrategy {
            private DefaultStrategy() {
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageSizingLogic.DimensionStrategy
            public void findDimensions(d5.f fVar) {
                fVar.onSuccess(new ImageDimensions());
            }
        }

        interface DimensionStrategy {
            void findDimensions(d5.f fVar);
        }

        private static class ExistingDimensions implements DimensionStrategy {
            private final int height;
            private final ImageDimensions maxSize;
            private final int width;

            ExistingDimensions(int i7, int i8, ImageDimensions imageDimensions) {
                this.width = i7;
                this.height = i8;
                this.maxSize = imageDimensions;
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageSizingLogic.DimensionStrategy
            public void findDimensions(d5.f fVar) {
                fVar.onSuccess(ImageSizingLogic.determineTargetDimensions(this.width, this.height, this.maxSize.getImageWidth(), this.maxSize.getImageHeight()));
            }
        }

        private static class ReadFromBitmap implements DimensionStrategy {
            final File file;
            private final ImageDimensions maxSize;

            ReadFromBitmap(File file, ImageDimensions imageDimensions) {
                this.maxSize = imageDimensions;
                this.file = file;
            }

            private ImageDimensions loadImageDimensions(@NonNull File file) {
                ImageDimensions imageDimensions = new ImageDimensions();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                imageDimensions.setDimensions(options.outWidth, options.outHeight);
                return imageDimensions;
            }

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageSizingLogic.DimensionStrategy
            public void findDimensions(d5.f fVar) {
                ImageDimensions imageDimensionsLoadImageDimensions = loadImageDimensions(this.file);
                fVar.onSuccess(ImageSizingLogic.determineTargetDimensions(imageDimensionsLoadImageDimensions.getImageWidth(), imageDimensionsLoadImageDimensions.getImageHeight(), this.maxSize.getImageWidth(), this.maxSize.getImageHeight()));
            }
        }

        private static class ReadFromPicasso implements DimensionStrategy {
            private static final List<y> TARGET_REFERENCE_TRAP = new ArrayList();
            private final ImageDimensions maxSize;
            private final u requestCreator;

            @Override // zendesk.support.request.CellAttachmentLoadingUtil.ImageSizingLogic.DimensionStrategy
            public void findDimensions(final d5.f fVar) {
                y yVar = new y() { // from class: zendesk.support.request.CellAttachmentLoadingUtil.ImageSizingLogic.ReadFromPicasso.1
                    @Override // com.squareup.picasso.y
                    public void onBitmapFailed(Exception exc, Drawable drawable) {
                        a.b("RequestActivity", "Unable to load image.", new Object[0]);
                        fVar.onSuccess(new ImageDimensions());
                        ReadFromPicasso.TARGET_REFERENCE_TRAP.remove(this);
                    }

                    @Override // com.squareup.picasso.y
                    public void onBitmapLoaded(Bitmap bitmap, q.e eVar) {
                        fVar.onSuccess(ImageSizingLogic.determineTargetDimensions(bitmap.getWidth(), bitmap.getHeight(), ReadFromPicasso.this.maxSize.getImageWidth(), ReadFromPicasso.this.maxSize.getImageHeight()));
                        ReadFromPicasso.TARGET_REFERENCE_TRAP.remove(this);
                    }

                    @Override // com.squareup.picasso.y
                    public void onPrepareLoad(Drawable drawable) {
                    }
                };
                TARGET_REFERENCE_TRAP.add(yVar);
                this.requestCreator.h(yVar);
            }

            private ReadFromPicasso(u uVar, ImageDimensions imageDimensions) {
                this.requestCreator = uVar;
                this.maxSize = imageDimensions;
            }
        }

        ImageSizingLogic(q qVar, Context context) {
            this.picasso = qVar;
            this.maxSize = getMaxSize(context);
        }

        private int calculateMaxWidth(Context context) {
            Resources resources = context.getResources();
            return (resources.getDisplayMetrics().widthPixels - resources.getDimensionPixelSize(R$dimen.zs_request_message_composer_expanded_side_margin)) - resources.getDimensionPixelSize(R$dimen.zs_request_message_margin_side);
        }

        static ImageDimensions determineTargetDimensions(int i7, int i8, int i9, int i10) {
            ImageDimensions imageDimensions = new ImageDimensions();
            int i11 = (int) (((double) i9) / ((((double) i7) * 1.0d) / ((double) i8)));
            if (i7 > i8) {
                if (i7 > i9) {
                    i7 = i9;
                    i8 = i11;
                }
            } else if (i8 > i11) {
                i7 = Math.min(i9, i7);
                i8 = i11;
            }
            imageDimensions.setDimensions(i7, Math.max(Math.min(i10, i8), 0));
            return imageDimensions;
        }

        private DimensionStrategy getDimensionStrategy(StateRequestAttachment stateRequestAttachment, ImageDimensions imageDimensions) {
            if (stateRequestAttachment.getHeight() > 0 && stateRequestAttachment.getWidth() > 0) {
                return new ExistingDimensions(stateRequestAttachment.getWidth(), stateRequestAttachment.getHeight(), imageDimensions);
            }
            if (f.b(stateRequestAttachment.getLocalUri()) && this.cachedDimensions.containsKey(stateRequestAttachment.getLocalUri())) {
                ImageDimensions imageDimensions2 = this.cachedDimensions.get(stateRequestAttachment.getLocalUri());
                return new ExistingDimensions(imageDimensions2.getImageWidth(), imageDimensions2.getImageHeight(), imageDimensions);
            }
            if (stateRequestAttachment.getLocalFile() != null && stateRequestAttachment.getLocalFile().exists() && stateRequestAttachment.getLocalFile().length() > 0) {
                return new ReadFromBitmap(stateRequestAttachment.getLocalFile(), imageDimensions);
            }
            if (f.b(stateRequestAttachment.getLocalUri()) && Uri.parse(stateRequestAttachment.getLocalUri()) != null) {
                return new ReadFromPicasso(this.picasso.j(Uri.parse(stateRequestAttachment.getLocalUri())), imageDimensions);
            }
            if (f.b(stateRequestAttachment.getUrl())) {
                return new ReadFromPicasso(this.picasso.l(stateRequestAttachment.getUrl()), imageDimensions);
            }
            a.b("RequestActivity", "Can't load dimensions. Id: %s", Long.valueOf(stateRequestAttachment.getId()));
            return new DefaultStrategy();
        }

        ImageDimensions getMaxSize() {
            return this.maxSize;
        }

        void loadDimensionsForAttachment(final StateRequestAttachment stateRequestAttachment, final d5.f fVar) {
            getDimensionStrategy(stateRequestAttachment, this.maxSize).findDimensions(new d5.f() { // from class: zendesk.support.request.CellAttachmentLoadingUtil.ImageSizingLogic.1
                @Override // d5.f
                public void onSuccess(ImageDimensions imageDimensions) {
                    if (f.b(stateRequestAttachment.getLocalUri()) && imageDimensions.areKnown()) {
                        ImageSizingLogic.this.cachedDimensions.put(stateRequestAttachment.getLocalUri(), imageDimensions);
                    }
                    fVar.onSuccess(imageDimensions);
                }

                @Override // d5.f
                public void onError(d5.a aVar) {
                }
            });
        }

        private ImageDimensions getMaxSize(Context context) {
            int iCalculateMaxWidth = calculateMaxWidth(context);
            return new ImageDimensions(iCalculateMaxWidth, (int) (((double) iCalculateMaxWidth) / ASPECT_RATIO));
        }

        static class ImageDimensions {
            private static final int UNKNOWN_DIMENSION = -1;
            private int imageHeight;
            private int imageWidth;

            ImageDimensions(int i7, int i8) {
                this.imageWidth = i7;
                this.imageHeight = i8;
            }

            boolean areKnown() {
                return (this.imageWidth == -1 || this.imageHeight == -1) ? false : true;
            }

            int getImageHeight() {
                return this.imageHeight;
            }

            int getImageWidth() {
                return this.imageWidth;
            }

            void setDimensions(int i7, int i8) {
                this.imageWidth = i7;
                this.imageHeight = i8;
            }

            public String toString() {
                return "ImageDimensions{width=" + this.imageWidth + ", height=" + this.imageHeight + '}';
            }

            ImageDimensions() {
                this.imageWidth = -1;
                this.imageHeight = -1;
            }
        }
    }

    CellAttachmentLoadingUtil(q qVar, Context context) {
        this.imageSizingLogic = new ImageSizingLogic(qVar, context);
        this.imageLoadingLogic = new ImageLoadingLogic(qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustImageViewDimensions(ImageView imageView, ImageSizingLogic.ImageDimensions imageDimensions) {
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = imageDimensions.getImageWidth();
        layoutParams.height = imageDimensions.getImageHeight();
        imageView.setLayoutParams(layoutParams);
    }

    void bindImage(final ImageView imageView, final StateRequestAttachment stateRequestAttachment) {
        if (this.imageLoadingLogic.isImageLoading(imageView, stateRequestAttachment)) {
            return;
        }
        this.imageLoadingLogic.setImageViewLoading(imageView, stateRequestAttachment);
        adjustImageViewDimensions(imageView, this.imageSizingLogic.getMaxSize());
        this.imageLoadingLogic.initImageView(imageView);
        this.imageSizingLogic.loadDimensionsForAttachment(stateRequestAttachment, new d5.f() { // from class: zendesk.support.request.CellAttachmentLoadingUtil.1
            @Override // d5.f
            public void onSuccess(ImageSizingLogic.ImageDimensions imageDimensions) {
                if (!imageDimensions.areKnown()) {
                    a.b("RequestActivity", "Unable retrieve image size. Id: %s", Long.valueOf(stateRequestAttachment.getId()));
                } else {
                    CellAttachmentLoadingUtil.this.adjustImageViewDimensions(imageView, imageDimensions);
                    CellAttachmentLoadingUtil.this.imageLoadingLogic.loadAttachment(imageView, stateRequestAttachment, imageDimensions);
                }
            }

            @Override // d5.f
            public void onError(d5.a aVar) {
            }
        });
    }
}
