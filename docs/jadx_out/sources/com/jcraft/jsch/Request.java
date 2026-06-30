package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
abstract class Request {
    private boolean reply = false;
    private Session session = null;
    private Channel channel = null;

    Request() {
    }

    void request(Session session, Channel channel) throws Exception {
        this.session = session;
        this.channel = channel;
        if (channel.connectTimeout > 0) {
            setReply(true);
        }
    }

    void setReply(boolean z7) {
        this.reply = z7;
    }

    boolean waitForReply() {
        return this.reply;
    }

    void write(Packet packet) throws Exception {
        if (this.reply) {
            this.channel.reply = -1;
        }
        this.session.write(packet);
        if (this.reply) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j7 = this.channel.connectTimeout;
            while (this.channel.isConnected() && this.channel.reply == -1) {
                try {
                    Thread.sleep(10L);
                } catch (Exception unused) {
                }
                if (j7 > 0 && System.currentTimeMillis() - jCurrentTimeMillis > j7) {
                    this.channel.reply = 0;
                    throw new JSchException("channel request: timeout");
                }
            }
            if (this.channel.reply == 0) {
                throw new JSchException("failed to send channel request");
            }
        }
    }
}
