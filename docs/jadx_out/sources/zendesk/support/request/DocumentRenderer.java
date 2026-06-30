package zendesk.support.request;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.QuoteSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.util.Xml;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.zendesk.sdk.R$color;
import com.zendesk.sdk.R$string;
import e5.f;
import e7.a;
import e7.b;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okhttp3.HttpUrl;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import zendesk.core.ActionHandler;
import zendesk.core.ActionHandlerRegistry;
import zendesk.support.UiUtils;

/* JADX INFO: loaded from: classes2.dex */
class DocumentRenderer {
    private final ActionHandlerRegistry actionHandlerRegistry;
    private final b configHelper;
    private final a configuration;
    private final Style.Factory styleFactory;

    /* JADX INFO: renamed from: zendesk.support.request.DocumentRenderer$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type;

        static {
            int[] iArr = new int[Node.Type.values().length];
            $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type = iArr;
            try {
                iArr[Node.Type.B.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H4.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H5.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.H6.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.I.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Code.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.A.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.P.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Div.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Br.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Img.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Li.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[Node.Type.Quote.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    static class Node {
        private final Map<String, String> attributes;
        private final List<Node> children;
        private final Node parent;
        private final String text;
        private final Type type;

        enum Type {
            B("b"),
            I("i"),
            Code("code"),
            H1("h1"),
            H2("h2"),
            H3("h3"),
            H4("h4"),
            H5("h5"),
            H6("h6"),
            Strong("strong"),
            U("u"),
            Em("em"),
            Br("br"),
            Hr("hr"),
            Div("div"),
            P("p"),
            Li("li"),
            A("a"),
            Ol("ol"),
            Ul("ul"),
            Img("img"),
            Quote("blockquote"),
            Text("$text"),
            Document("$document"),
            Unknown("$unknown");

            private final String tag;

            Type(String str) {
                this.tag = str;
            }

            static Type forTag(String str) {
                for (Type type : values()) {
                    if (type.getTag().equalsIgnoreCase(str)) {
                        return type;
                    }
                }
                return Unknown;
            }

            public String getTag() {
                return this.tag;
            }
        }

        private Node(Type type, String str, List<Node> list, Node node, Map<String, String> map) {
            this.type = type;
            this.text = str;
            this.children = list;
            this.parent = node;
            this.attributes = map;
        }

        static Node withContent(Node node, String str, Map<String, String> map) {
            return new Node(Type.Text, str, new ArrayList(), node, map);
        }

        static Node withTag(String str, Node node, Map<String, String> map) {
            return new Node(Type.forTag(str), null, new ArrayList(), node, map);
        }

        void addChild(Node node) {
            this.children.add(node);
        }

        Map<String, String> getAttributes() {
            return this.attributes;
        }

        List<Node> getChildren() {
            return this.children;
        }

        public Node getParent() {
            return this.parent;
        }

        public CharSequence getText() {
            return this.text;
        }

        public Type getType() {
            return this.type;
        }
    }

    static class RichRenderingDocument {
        private final String fallbackText;
        private final Node tree;

        RichRenderingDocument(Node node, String str) {
            this.tree = node;
            this.fallbackText = str;
        }

        String getFallbackText() {
            return this.fallbackText;
        }

        Node getNodeTree() {
            return this.tree;
        }

        boolean isValid() {
            Node node = this.tree;
            return (node == null || node.getChildren().isEmpty()) ? false : true;
        }
    }

    interface Style {

        public static class Bold implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.applySpans(SpannableHelper.foldStrings(list), new StyleSpan(1));
            }
        }

        public static class Br implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.foldStrings(Arrays.asList(SpannableHelper.foldStrings(list), f.f7779b));
            }
        }

        public static class CodeSpan implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.applySpans(SpannableHelper.foldStrings(list), new TypefaceSpan("monospace"));
            }
        }

        public static class Factory {
            private final Context context;

            Factory(Context context) {
                this.context = context;
            }

            Style getStyleForType(Node.Type type) {
                switch (AnonymousClass1.$SwitchMap$zendesk$support$request$DocumentRenderer$Node$Type[type.ordinal()]) {
                    case 1:
                        return new Bold();
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return new Header();
                    case 8:
                        return new Italic();
                    case 9:
                        return new CodeSpan();
                    case 10:
                        return new Link();
                    case 11:
                    case 12:
                    case 13:
                        return new Br();
                    case 14:
                        return new Image(this.context.getResources());
                    case 15:
                        return new Li();
                    case 16:
                        return new QuotationSpan(UiUtils.themeAttributeToColor(R.attr.textColorHint, this.context, R$color.zs_fallback_text_color));
                    default:
                        return new Unknown();
                }
            }

            @SuppressLint({"InlinedApi"})
            Spannable getStyledText(CharSequence charSequence) {
                return charSequence != null ? new SpannableString(charSequence.toString().replaceAll("&nbsp;", " ")) : new SpannableString("");
            }
        }

        public static class Header extends Bold {
            @Override // zendesk.support.request.DocumentRenderer.Style.Bold, zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.foldStrings(Arrays.asList(super.applyStyle(list, map), f.f7779b));
            }
        }

        public static class Image implements Style {
            private final Resources resources;

            Image(Resources resources) {
                this.resources = resources;
            }

            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                String str = map.get("src");
                if (str == null || str.isEmpty()) {
                    return SpannableHelper.applySpans(new SpannableString("Image"), new Object[0]);
                }
                String strQueryParameter = HttpUrl.parse(str).queryParameter("name");
                return SpannableHelper.applySpans(new SpannableString(String.format(this.resources.getString(R$string.request_message_inline_image_title_format), strQueryParameter != null ? strQueryParameter : "Image")), new URLSpan(str));
            }
        }

        public static class Italic implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.applySpans(SpannableHelper.foldStrings(list), new StyleSpan(2));
            }
        }

        public static class Li implements Style {
            public static final String INDEX_ATTRIBUTE = "_index";
            public static final String PARENT_ATTRIBUTE = "_parent";
            public static final String UNICODE_BULLET = "•";

            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                String str = "";
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("");
                String str2 = (map == null || !map.containsKey(PARENT_ATTRIBUTE)) ? "" : map.get(PARENT_ATTRIBUTE);
                if (map != null && map.containsKey(INDEX_ATTRIBUTE)) {
                    str = map.get(INDEX_ATTRIBUTE);
                }
                for (CharSequence charSequence : list) {
                    if (f.b(str2)) {
                        if (str2.equalsIgnoreCase("ol")) {
                            spannableStringBuilder.append((CharSequence) str);
                            if (f.b(str)) {
                                spannableStringBuilder.append((CharSequence) ". ");
                            }
                        } else if (str2.equalsIgnoreCase("ul")) {
                            spannableStringBuilder.append((CharSequence) UNICODE_BULLET).append((CharSequence) " ");
                        }
                    }
                    spannableStringBuilder.append(charSequence);
                    spannableStringBuilder.append((CharSequence) f.f7779b);
                }
                return new SpannableString(spannableStringBuilder);
            }
        }

        public static class Link implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                SpannableString spannableStringFoldStrings = SpannableHelper.foldStrings(list);
                String str = map.get("href");
                return f.b(str) ? SpannableHelper.applySpans(spannableStringFoldStrings, new URLSpan(str)) : spannableStringFoldStrings;
            }
        }

        public static class QuotationSpan implements Style {
            private int quoteColor;

            QuotationSpan(@ColorInt int i7) {
                this.quoteColor = i7;
            }

            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(" ");
                arrayList.addAll(list);
                return SpannableHelper.applySpans(SpannableHelper.foldStrings(arrayList), new QuoteSpan(this.quoteColor), new ForegroundColorSpan(this.quoteColor));
            }
        }

        public static class SpannableHelper {
            private SpannableHelper() {
            }

            static SpannableString applySpans(CharSequence charSequence, Object... objArr) {
                SpannableString spannableString = new SpannableString(charSequence);
                if (objArr != null) {
                    for (Object obj : objArr) {
                        if (obj != null) {
                            spannableString.setSpan(obj, 0, spannableString.length(), 33);
                        }
                    }
                }
                return spannableString;
            }

            static SpannableString foldStrings(List<CharSequence> list) {
                return new SpannableString(TextUtils.concat((CharSequence[]) list.toArray(new CharSequence[list.size()])));
            }

            static SpannableString trimSpannable(Spannable spannable) {
                String string = spannable.toString();
                int i7 = 0;
                while (string.length() > 0 && string.startsWith("\n")) {
                    string = string.substring(1);
                    i7++;
                }
                int i8 = 0;
                while (string.length() > 0 && string.endsWith("\n")) {
                    string = string.substring(0, string.length() - 1);
                    i8++;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable);
                if (spannableStringBuilder.length() > 0 && spannable.length() - i8 > 0 && spannable.length() - i8 != spannable.length()) {
                    spannableStringBuilder = spannableStringBuilder.delete(spannable.length() - i8, spannable.length());
                }
                if (i7 > 0 && i7 < spannable.length()) {
                    spannableStringBuilder = spannableStringBuilder.delete(0, i7);
                }
                return new SpannableString(spannableStringBuilder);
            }
        }

        public static class Unknown implements Style {
            @Override // zendesk.support.request.DocumentRenderer.Style
            public Spannable applyStyle(List<CharSequence> list, Map<String, String> map) {
                return SpannableHelper.foldStrings(list);
            }
        }

        Spannable applyStyle(List<CharSequence> list, Map<String, String> map);
    }

    static class ZendeskUrlSpan extends URLSpan {
        private final b configHelper;
        private final a configuration;
        private final ActionHandlerRegistry registry;

        ZendeskUrlSpan(String str, @NonNull ActionHandlerRegistry actionHandlerRegistry, @NonNull b bVar, @Nullable a aVar) {
            super(str);
            this.registry = actionHandlerRegistry;
            this.configHelper = bVar;
            this.configuration = aVar;
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(View view) {
            String url = getURL();
            if (f.d(url)) {
                super.onClick(view);
                return;
            }
            ActionHandler actionHandlerHandlerByAction = this.registry.handlerByAction(url);
            if (actionHandlerHandlerByAction == null) {
                super.onClick(view);
                return;
            }
            HashMap map = new HashMap();
            map.put("help_center_view_article", url);
            this.configHelper.d(map, this.configuration);
            actionHandlerHandlerByAction.handle(map, view.getContext());
        }
    }

    DocumentRenderer(@NonNull Context context, @NonNull ActionHandlerRegistry actionHandlerRegistry, @NonNull b bVar, @Nullable a aVar) {
        this.styleFactory = new Style.Factory(context);
        this.actionHandlerRegistry = actionHandlerRegistry;
        this.configHelper = bVar;
        this.configuration = aVar;
    }

    private Spannable installClickableLinks(Spannable spannable) {
        return replaceUrlSpans(linkifyAll(spannable));
    }

    private static Spannable linkifyAll(Spannable spannable) {
        SpannableString spannableString = new SpannableString(spannable);
        if (Linkify.addLinks(spannableString, 15)) {
            for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
                spannable.setSpan(uRLSpan, spannableString.getSpanStart(uRLSpan), spannableString.getSpanEnd(uRLSpan), 33);
            }
        }
        return spannable;
    }

    private Spannable replaceUrlSpans(Spannable spannable) {
        SpannableString spannableString = new SpannableString(spannable);
        for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
            String url = uRLSpan.getURL();
            int spanStart = spannableString.getSpanStart(uRLSpan);
            int spanEnd = spannableString.getSpanEnd(uRLSpan);
            spannableString.removeSpan(uRLSpan);
            spannableString.setSpan(new ZendeskUrlSpan(url, this.actionHandlerRegistry, this.configHelper, this.configuration), spanStart, spanEnd, 33);
        }
        return spannableString;
    }

    @VisibleForTesting
    Spannable reduce(Node node) {
        Node.Type type = node.getType();
        List<Node> children = node.getChildren();
        if (type == Node.Type.Text) {
            return this.styleFactory.getStyledText(node.getText());
        }
        if (type == Node.Type.Ol || type == Node.Type.Ul) {
            int i7 = 0;
            for (Node node2 : node.children) {
                node2.attributes.put(Style.Li.PARENT_ATTRIBUTE, type.name());
                i7++;
                node2.attributes.put(Style.Li.INDEX_ATTRIBUTE, String.valueOf(i7));
            }
        }
        ArrayList arrayList = new ArrayList(children.size());
        Iterator<Node> it = children.iterator();
        while (it.hasNext()) {
            arrayList.add(reduce(it.next()));
        }
        return this.styleFactory.getStyleForType(type).applyStyle(arrayList, node.getAttributes());
    }

    CharSequence render(RichRenderingDocument richRenderingDocument) {
        return richRenderingDocument.isValid() ? render(richRenderingDocument.getNodeTree()) : installClickableLinks(new SpannableString(richRenderingDocument.getFallbackText()));
    }

    private CharSequence render(Node node) {
        return Style.SpannableHelper.trimSpannable(installClickableLinks(reduce(node)));
    }

    @VisibleForTesting
    DocumentRenderer(Style.Factory factory, ActionHandlerRegistry actionHandlerRegistry, b bVar, a aVar) {
        this.styleFactory = factory;
        this.actionHandlerRegistry = actionHandlerRegistry;
        this.configHelper = bVar;
        this.configuration = aVar;
    }

    static class HtmlParser {
        private static final Set<String> UNCLOSED_TAGS = new HashSet(Arrays.asList("br", "hr", "img"));
        private final XmlPullParser xpp;

        HtmlParser() {
            XmlPullParser xmlPullParserNewPullParser = null;
            try {
                try {
                    XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                    xmlPullParserFactoryNewInstance.setValidating(false);
                    xmlPullParserFactoryNewInstance.setFeature(Xml.FEATURE_RELAXED, true);
                    xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                } catch (XmlPullParserException e8) {
                    c5.a.k("RequestActivity", "Unable to parse rich text. Error: '%s' | '%s'", e8.getLocalizedMessage());
                }
            } finally {
                this.xpp = null;
            }
        }

        private Node endTag(Node node) {
            return node.getParent();
        }

        private Map<String, String> getAttributes() {
            int attributeCount = this.xpp.getAttributeCount();
            HashMap map = new HashMap(Math.max(0, attributeCount));
            if (attributeCount > 0) {
                for (int i7 = 0; i7 < attributeCount; i7++) {
                    map.put(this.xpp.getAttributeName(i7), this.xpp.getAttributeValue(i7));
                }
            }
            return map;
        }

        private Node startDocument() {
            return Node.withTag(Node.Type.Document.getTag(), null, getAttributes());
        }

        private Node startTag(Node node) {
            String name = this.xpp.getName();
            Node nodeWithTag = Node.withTag(name, node, getAttributes());
            node.addChild(nodeWithTag);
            return UNCLOSED_TAGS.contains(name) ? node : nodeWithTag;
        }

        private void text(Node node) {
            String text = this.xpp.getText();
            if (f.b(text)) {
                node.addChild(Node.withContent(node, text, getAttributes()));
            }
        }

        @NonNull
        RichRenderingDocument parse(String str, String str2) {
            try {
                this.xpp.setInput(new StringReader(str));
                int eventType = this.xpp.getEventType();
                Node nodeStartDocument = null;
                Node nodeEndTag = null;
                while (eventType != 1) {
                    if (eventType == 0) {
                        nodeStartDocument = startDocument();
                        nodeEndTag = nodeStartDocument;
                    } else if (eventType == 2) {
                        nodeEndTag = startTag(nodeEndTag);
                    } else if (eventType == 3) {
                        nodeEndTag = endTag(nodeEndTag);
                    } else if (eventType == 4) {
                        text(nodeEndTag);
                    }
                    eventType = this.xpp.next();
                }
                if (nodeStartDocument == nodeEndTag) {
                    return new RichRenderingDocument(nodeStartDocument, str2);
                }
            } catch (Exception e8) {
                c5.a.k("RequestActivity", "Unable to parse rich text. Error: '%s' | '%s'", e8.getLocalizedMessage(), str);
            }
            return new RichRenderingDocument(null, str2);
        }

        @VisibleForTesting
        HtmlParser(XmlPullParser xmlPullParser) {
            this.xpp = xmlPullParser;
        }
    }
}
