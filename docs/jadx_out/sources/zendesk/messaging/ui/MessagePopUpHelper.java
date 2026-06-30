package zendesk.messaging.ui;

import android.view.MenuItem;
import android.view.View;
import androidx.annotation.MenuRes;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.view.GravityCompat;
import java.util.Set;
import zendesk.messaging.R$id;
import zendesk.messaging.R$menu;

/* JADX INFO: loaded from: classes2.dex */
abstract class MessagePopUpHelper {

    enum Option {
        COPY,
        RETRY,
        DELETE
    }

    @Nullable
    private static PopupMenu.OnMenuItemClickListener createOnMenuItemClickListener(MessageActionListener messageActionListener, String str) {
        if (messageActionListener == null) {
            return null;
        }
        return new PopupMenu.OnMenuItemClickListener(messageActionListener, str) { // from class: zendesk.messaging.ui.MessagePopUpHelper.1
            final /* synthetic */ MessageActionListener val$messageActionListener;
            final /* synthetic */ String val$messagingItemId;

            {
                this.val$messagingItemId = str;
            }

            @Override // androidx.appcompat.widget.PopupMenu.OnMenuItemClickListener
            public boolean onMenuItemClick(MenuItem menuItem) {
                if (menuItem.getItemId() == R$id.zui_failed_message_retry) {
                    this.val$messageActionListener.retry(this.val$messagingItemId);
                    return true;
                }
                if (menuItem.getItemId() == R$id.zui_failed_message_delete) {
                    this.val$messageActionListener.delete(this.val$messagingItemId);
                    return true;
                }
                if (menuItem.getItemId() != R$id.zui_message_copy) {
                    return false;
                }
                this.val$messageActionListener.copy(this.val$messagingItemId);
                return true;
            }
        };
    }

    private static PopupMenu createPopUpMenu(View view, @MenuRes int i7, PopupMenu.OnMenuItemClickListener onMenuItemClickListener) {
        PopupMenu popupMenu = new PopupMenu(view.getContext(), view);
        popupMenu.inflate(i7);
        popupMenu.setOnMenuItemClickListener(onMenuItemClickListener);
        popupMenu.setGravity(GravityCompat.END);
        return popupMenu;
    }

    static void showPopUpMenu(View view, Set<Option> set, MessageActionListener messageActionListener, String str) {
        PopupMenu popupMenuCreatePopUpMenu = createPopUpMenu(view, R$menu.zui_message_options_copy_retry_delete, createOnMenuItemClickListener(messageActionListener, str));
        popupMenuCreatePopUpMenu.getMenu().getItem(0).setVisible(set.contains(Option.COPY));
        popupMenuCreatePopUpMenu.getMenu().getItem(1).setVisible(set.contains(Option.RETRY));
        popupMenuCreatePopUpMenu.getMenu().getItem(2).setVisible(set.contains(Option.DELETE));
        popupMenuCreatePopUpMenu.show();
    }
}
