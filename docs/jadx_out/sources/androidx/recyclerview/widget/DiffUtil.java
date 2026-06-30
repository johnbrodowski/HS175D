package androidx.recyclerview.widget;

import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DiffUtil {
    private static final Comparator<Snake> SNAKE_COMPARATOR = new Comparator<Snake>() { // from class: androidx.recyclerview.widget.DiffUtil.1
        @Override // java.util.Comparator
        public int compare(Snake snake, Snake snake2) {
            int i7 = snake.f208x - snake2.f208x;
            return i7 == 0 ? snake.f209y - snake2.f209y : i7;
        }
    };

    public static abstract class Callback {
        public abstract boolean areContentsTheSame(int i7, int i8);

        public abstract boolean areItemsTheSame(int i7, int i8);

        @Nullable
        public Object getChangePayload(int i7, int i8) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    public static class DiffResult {
        private static final int FLAG_CHANGED = 2;
        private static final int FLAG_IGNORE = 16;
        private static final int FLAG_MASK = 31;
        private static final int FLAG_MOVED_CHANGED = 4;
        private static final int FLAG_MOVED_NOT_CHANGED = 8;
        private static final int FLAG_NOT_CHANGED = 1;
        private static final int FLAG_OFFSET = 5;
        public static final int NO_POSITION = -1;
        private final Callback mCallback;
        private final boolean mDetectMoves;
        private final int[] mNewItemStatuses;
        private final int mNewListSize;
        private final int[] mOldItemStatuses;
        private final int mOldListSize;
        private final List<Snake> mSnakes;

        DiffResult(Callback callback, List<Snake> list, int[] iArr, int[] iArr2, boolean z7) {
            this.mSnakes = list;
            this.mOldItemStatuses = iArr;
            this.mNewItemStatuses = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.mCallback = callback;
            this.mOldListSize = callback.getOldListSize();
            this.mNewListSize = callback.getNewListSize();
            this.mDetectMoves = z7;
            addRootSnake();
            findMatchingItems();
        }

        private void addRootSnake() {
            Snake snake = this.mSnakes.isEmpty() ? null : this.mSnakes.get(0);
            if (snake != null && snake.f208x == 0 && snake.f209y == 0) {
                return;
            }
            Snake snake2 = new Snake();
            snake2.f208x = 0;
            snake2.f209y = 0;
            snake2.removal = false;
            snake2.size = 0;
            snake2.reverse = false;
            this.mSnakes.add(0, snake2);
        }

        private void dispatchAdditions(List<PostponedUpdate> list, ListUpdateCallback listUpdateCallback, int i7, int i8, int i9) {
            if (!this.mDetectMoves) {
                listUpdateCallback.onInserted(i7, i8);
                return;
            }
            for (int i10 = i8 - 1; i10 >= 0; i10--) {
                int i11 = i9 + i10;
                int i12 = this.mNewItemStatuses[i11];
                int i13 = i12 & 31;
                if (i13 == 0) {
                    listUpdateCallback.onInserted(i7, 1);
                    Iterator<PostponedUpdate> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().currentPos++;
                    }
                } else if (i13 == 4 || i13 == 8) {
                    int i14 = i12 >> 5;
                    listUpdateCallback.onMoved(removePostponedUpdate(list, i14, true).currentPos, i7);
                    if (i13 == 4) {
                        listUpdateCallback.onChanged(i7, 1, this.mCallback.getChangePayload(i14, i11));
                    }
                } else {
                    if (i13 != 16) {
                        throw new IllegalStateException("unknown flag for pos " + i11 + " " + Long.toBinaryString(i13));
                    }
                    list.add(new PostponedUpdate(i11, i7, false));
                }
            }
        }

        private void dispatchRemovals(List<PostponedUpdate> list, ListUpdateCallback listUpdateCallback, int i7, int i8, int i9) {
            if (!this.mDetectMoves) {
                listUpdateCallback.onRemoved(i7, i8);
                return;
            }
            for (int i10 = i8 - 1; i10 >= 0; i10--) {
                int i11 = i9 + i10;
                int i12 = this.mOldItemStatuses[i11];
                int i13 = i12 & 31;
                if (i13 == 0) {
                    listUpdateCallback.onRemoved(i7 + i10, 1);
                    Iterator<PostponedUpdate> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().currentPos--;
                    }
                } else if (i13 == 4 || i13 == 8) {
                    int i14 = i12 >> 5;
                    PostponedUpdate postponedUpdateRemovePostponedUpdate = removePostponedUpdate(list, i14, false);
                    listUpdateCallback.onMoved(i7 + i10, postponedUpdateRemovePostponedUpdate.currentPos - 1);
                    if (i13 == 4) {
                        listUpdateCallback.onChanged(postponedUpdateRemovePostponedUpdate.currentPos - 1, 1, this.mCallback.getChangePayload(i11, i14));
                    }
                } else {
                    if (i13 != 16) {
                        throw new IllegalStateException("unknown flag for pos " + i11 + " " + Long.toBinaryString(i13));
                    }
                    list.add(new PostponedUpdate(i11, i7 + i10, true));
                }
            }
        }

        private void findAddition(int i7, int i8, int i9) {
            if (this.mOldItemStatuses[i7 - 1] != 0) {
                return;
            }
            findMatchingItem(i7, i8, i9, false);
        }

        private boolean findMatchingItem(int i7, int i8, int i9, boolean z7) {
            int i10;
            int i11;
            int i12;
            if (z7) {
                i8--;
                i11 = i7;
                i10 = i8;
            } else {
                i10 = i7 - 1;
                i11 = i10;
            }
            while (i9 >= 0) {
                Snake snake = this.mSnakes.get(i9);
                int i13 = snake.f208x;
                int i14 = snake.size;
                int i15 = i13 + i14;
                int i16 = snake.f209y + i14;
                if (z7) {
                    for (int i17 = i11 - 1; i17 >= i15; i17--) {
                        if (this.mCallback.areItemsTheSame(i17, i10)) {
                            i12 = this.mCallback.areContentsTheSame(i17, i10) ? 8 : 4;
                            this.mNewItemStatuses[i10] = (i17 << 5) | 16;
                            this.mOldItemStatuses[i17] = (i10 << 5) | i12;
                            return true;
                        }
                    }
                } else {
                    for (int i18 = i8 - 1; i18 >= i16; i18--) {
                        if (this.mCallback.areItemsTheSame(i10, i18)) {
                            i12 = this.mCallback.areContentsTheSame(i10, i18) ? 8 : 4;
                            int i19 = i7 - 1;
                            this.mOldItemStatuses[i19] = (i18 << 5) | 16;
                            this.mNewItemStatuses[i18] = (i19 << 5) | i12;
                            return true;
                        }
                    }
                }
                i11 = snake.f208x;
                i8 = snake.f209y;
                i9--;
            }
            return false;
        }

        private void findMatchingItems() {
            int i7 = this.mOldListSize;
            int i8 = this.mNewListSize;
            for (int size = this.mSnakes.size() - 1; size >= 0; size--) {
                Snake snake = this.mSnakes.get(size);
                int i9 = snake.f208x;
                int i10 = snake.size;
                int i11 = i9 + i10;
                int i12 = snake.f209y + i10;
                if (this.mDetectMoves) {
                    while (i7 > i11) {
                        findAddition(i7, i8, size);
                        i7--;
                    }
                    while (i8 > i12) {
                        findRemoval(i7, i8, size);
                        i8--;
                    }
                }
                for (int i13 = 0; i13 < snake.size; i13++) {
                    int i14 = snake.f208x + i13;
                    int i15 = snake.f209y + i13;
                    int i16 = this.mCallback.areContentsTheSame(i14, i15) ? 1 : 2;
                    this.mOldItemStatuses[i14] = (i15 << 5) | i16;
                    this.mNewItemStatuses[i15] = (i14 << 5) | i16;
                }
                i7 = snake.f208x;
                i8 = snake.f209y;
            }
        }

        private void findRemoval(int i7, int i8, int i9) {
            if (this.mNewItemStatuses[i8 - 1] != 0) {
                return;
            }
            findMatchingItem(i7, i8, i9, true);
        }

        private static PostponedUpdate removePostponedUpdate(List<PostponedUpdate> list, int i7, boolean z7) {
            int size = list.size() - 1;
            while (size >= 0) {
                PostponedUpdate postponedUpdate = list.get(size);
                if (postponedUpdate.posInOwnerList == i7 && postponedUpdate.removal == z7) {
                    list.remove(size);
                    while (size < list.size()) {
                        list.get(size).currentPos += z7 ? 1 : -1;
                        size++;
                    }
                    return postponedUpdate;
                }
                size--;
            }
            return null;
        }

        public int convertNewPositionToOld(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i7) {
            if (i7 >= 0 && i7 < this.mNewListSize) {
                int i8 = this.mNewItemStatuses[i7];
                if ((i8 & 31) == 0) {
                    return -1;
                }
                return i8 >> 5;
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i7 + ", new list size = " + this.mNewListSize);
        }

        public int convertOldPositionToNew(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i7) {
            if (i7 >= 0 && i7 < this.mOldListSize) {
                int i8 = this.mOldItemStatuses[i7];
                if ((i8 & 31) == 0) {
                    return -1;
                }
                return i8 >> 5;
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i7 + ", old list size = " + this.mOldListSize);
        }

        public void dispatchUpdatesTo(@NonNull RecyclerView.Adapter adapter) {
            dispatchUpdatesTo(new AdapterListUpdateCallback(adapter));
        }

        @VisibleForTesting
        List<Snake> getSnakes() {
            return this.mSnakes;
        }

        public void dispatchUpdatesTo(@NonNull ListUpdateCallback listUpdateCallback) {
            BatchingListUpdateCallback batchingListUpdateCallback = listUpdateCallback instanceof BatchingListUpdateCallback ? (BatchingListUpdateCallback) listUpdateCallback : new BatchingListUpdateCallback(listUpdateCallback);
            List<PostponedUpdate> arrayList = new ArrayList<>();
            int i7 = this.mOldListSize;
            int i8 = this.mNewListSize;
            for (int size = this.mSnakes.size() - 1; size >= 0; size--) {
                Snake snake = this.mSnakes.get(size);
                int i9 = snake.size;
                int i10 = snake.f208x + i9;
                int i11 = snake.f209y + i9;
                if (i10 < i7) {
                    dispatchRemovals(arrayList, batchingListUpdateCallback, i10, i7 - i10, i10);
                }
                if (i11 < i8) {
                    dispatchAdditions(arrayList, batchingListUpdateCallback, i10, i8 - i11, i11);
                }
                for (int i12 = i9 - 1; i12 >= 0; i12--) {
                    int[] iArr = this.mOldItemStatuses;
                    int i13 = snake.f208x;
                    if ((iArr[i13 + i12] & 31) == 2) {
                        batchingListUpdateCallback.onChanged(i13 + i12, 1, this.mCallback.getChangePayload(i13 + i12, snake.f209y + i12));
                    }
                }
                i7 = snake.f208x;
                i8 = snake.f209y;
            }
            batchingListUpdateCallback.dispatchLastEvent();
        }
    }

    public static abstract class ItemCallback<T> {
        public abstract boolean areContentsTheSame(@NonNull T t7, @NonNull T t8);

        public abstract boolean areItemsTheSame(@NonNull T t7, @NonNull T t8);

        @Nullable
        public Object getChangePayload(@NonNull T t7, @NonNull T t8) {
            return null;
        }
    }

    private static class PostponedUpdate {
        int currentPos;
        int posInOwnerList;
        boolean removal;

        public PostponedUpdate(int i7, int i8, boolean z7) {
            this.posInOwnerList = i7;
            this.currentPos = i8;
            this.removal = z7;
        }
    }

    static class Range {
        int newListEnd;
        int newListStart;
        int oldListEnd;
        int oldListStart;

        public Range() {
        }

        public Range(int i7, int i8, int i9, int i10) {
            this.oldListStart = i7;
            this.oldListEnd = i8;
            this.newListStart = i9;
            this.newListEnd = i10;
        }
    }

    static class Snake {
        boolean removal;
        boolean reverse;
        int size;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f208x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f209y;

        Snake() {
        }
    }

    private DiffUtil() {
    }

    @NonNull
    public static DiffResult calculateDiff(@NonNull Callback callback) {
        return calculateDiff(callback, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:52:0x00ca
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static androidx.recyclerview.widget.DiffUtil.Snake diffPartial(androidx.recyclerview.widget.DiffUtil.Callback r19, int r20, int r21, int r22, int r23, int[] r24, int[] r25, int r26) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.DiffUtil.diffPartial(androidx.recyclerview.widget.DiffUtil$Callback, int, int, int, int, int[], int[], int):androidx.recyclerview.widget.DiffUtil$Snake");
    }

    @NonNull
    public static DiffResult calculateDiff(@NonNull Callback callback, boolean z7) {
        int oldListSize = callback.getOldListSize();
        int newListSize = callback.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new Range(0, oldListSize, 0, newListSize));
        int iAbs = oldListSize + newListSize + Math.abs(oldListSize - newListSize);
        int i7 = iAbs * 2;
        int[] iArr = new int[i7];
        int[] iArr2 = new int[i7];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            Range range = (Range) arrayList2.remove(arrayList2.size() - 1);
            Snake snakeDiffPartial = diffPartial(callback, range.oldListStart, range.oldListEnd, range.newListStart, range.newListEnd, iArr, iArr2, iAbs);
            if (snakeDiffPartial != null) {
                if (snakeDiffPartial.size > 0) {
                    arrayList.add(snakeDiffPartial);
                }
                snakeDiffPartial.f208x += range.oldListStart;
                snakeDiffPartial.f209y += range.newListStart;
                Range range2 = arrayList3.isEmpty() ? new Range() : (Range) arrayList3.remove(arrayList3.size() - 1);
                range2.oldListStart = range.oldListStart;
                range2.newListStart = range.newListStart;
                if (snakeDiffPartial.reverse) {
                    range2.oldListEnd = snakeDiffPartial.f208x;
                    range2.newListEnd = snakeDiffPartial.f209y;
                } else if (snakeDiffPartial.removal) {
                    range2.oldListEnd = snakeDiffPartial.f208x - 1;
                    range2.newListEnd = snakeDiffPartial.f209y;
                } else {
                    range2.oldListEnd = snakeDiffPartial.f208x;
                    range2.newListEnd = snakeDiffPartial.f209y - 1;
                }
                arrayList2.add(range2);
                if (!snakeDiffPartial.reverse) {
                    int i8 = snakeDiffPartial.f208x;
                    int i9 = snakeDiffPartial.size;
                    range.oldListStart = i8 + i9;
                    range.newListStart = snakeDiffPartial.f209y + i9;
                } else if (snakeDiffPartial.removal) {
                    int i10 = snakeDiffPartial.f208x;
                    int i11 = snakeDiffPartial.size;
                    range.oldListStart = i10 + i11 + 1;
                    range.newListStart = snakeDiffPartial.f209y + i11;
                } else {
                    int i12 = snakeDiffPartial.f208x;
                    int i13 = snakeDiffPartial.size;
                    range.oldListStart = i12 + i13;
                    range.newListStart = snakeDiffPartial.f209y + i13 + 1;
                }
                arrayList2.add(range);
            } else {
                arrayList3.add(range);
            }
        }
        Collections.sort(arrayList, SNAKE_COMPARATOR);
        return new DiffResult(callback, arrayList, iArr, iArr2, z7);
    }
}
