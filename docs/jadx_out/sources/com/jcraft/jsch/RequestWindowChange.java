package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
class RequestWindowChange extends Request {
    int width_columns = 80;
    int height_rows = 24;
    int width_pixels = 640;
    int height_pixels = 480;

    RequestWindowChange() {
    }

    @Override // com.jcraft.jsch.Request
    public void request(Session session, Channel channel) throws Exception {
        super.request(session, channel);
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 98);
        buffer.putInt(channel.getRecipient());
        buffer.putString(Util.str2byte("window-change"));
        buffer.putByte(waitForReply() ? (byte) 1 : (byte) 0);
        buffer.putInt(this.width_columns);
        buffer.putInt(this.height_rows);
        buffer.putInt(this.width_pixels);
        buffer.putInt(this.height_pixels);
        write(packet);
    }

    void setSize(int i7, int i8, int i9, int i10) {
        this.width_columns = i7;
        this.height_rows = i8;
        this.width_pixels = i9;
        this.height_pixels = i10;
    }
}
