package zendesk.support.guide;

import java.util.List;
import zendesk.support.HelpItem;

/* JADX INFO: loaded from: classes2.dex */
public interface HelpMvp$View {
    void addItem(int i7, HelpItem helpItem);

    void removeItem(int i7);

    void showItems(List<HelpItem> list);
}
