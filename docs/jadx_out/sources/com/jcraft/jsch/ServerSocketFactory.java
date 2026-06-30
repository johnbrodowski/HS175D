package com.jcraft.jsch;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;

/* JADX INFO: loaded from: classes.dex */
public interface ServerSocketFactory {
    ServerSocket createServerSocket(int i7, int i8, InetAddress inetAddress) throws IOException;
}
