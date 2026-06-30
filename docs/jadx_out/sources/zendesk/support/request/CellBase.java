package zendesk.support.request;

import android.graphics.Rect;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import java.util.Date;
import zendesk.support.request.CellType;
import zendesk.support.request.ComponentRequestAdapter;

/* JADX INFO: loaded from: classes2.dex */
abstract class CellBase implements CellType.Base {
    static final int GROUP_ID_END_USER = -2147483647;
    static final int GROUP_ID_SYSTEM_MESSAGE = Integer.MIN_VALUE;
    static final long ID_SYSTEM_MESSAGE_REQUEST_CLOSED = -9223372036854775807L;
    static final long ID_SYSTEM_MESSAGE_REQUEST_CREATED = Long.MIN_VALUE;
    private final long groupId;
    private final long id;
    private final int layoutId;
    private final Date timestamp;
    protected final CellBindHelper utils;
    private int positionType = 1;
    private Rect insets = new Rect(0, 0, 0, 0);

    CellBase(CellBindHelper cellBindHelper, @LayoutRes int i7, long j7, long j8, Date date) {
        this.utils = cellBindHelper;
        this.layoutId = i7;
        this.id = j7;
        this.groupId = j8;
        this.timestamp = date;
    }

    @Override // zendesk.support.request.CellType.Base
    public abstract boolean areContentsTheSame(CellType.Base base);

    @Override // zendesk.support.request.CellType.Base
    public abstract void bind(@NonNull ComponentRequestAdapter.RequestViewHolder requestViewHolder);

    @Override // zendesk.support.request.CellType.Base
    public long getGroupId() {
        return this.groupId;
    }

    @Override // zendesk.support.request.CellType.Base
    public Rect getInsets() {
        return this.insets;
    }

    @Override // zendesk.support.request.CellType.Base
    @LayoutRes
    public int getLayoutId() {
        return this.layoutId;
    }

    @Override // zendesk.support.request.CellType.Base
    public int getPositionType() {
        return this.positionType;
    }

    @Override // zendesk.support.request.CellType.Base
    public Date getTimeStamp() {
        return this.timestamp;
    }

    @Override // zendesk.support.request.CellType.Base
    public long getUniqueId() {
        return this.id;
    }

    @Override // zendesk.support.request.CellType.Base
    public void setPositionType(int i7) {
        this.positionType = i7 | this.positionType;
    }
}
