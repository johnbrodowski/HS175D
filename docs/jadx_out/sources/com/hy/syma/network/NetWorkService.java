package com.hy.syma.network;

import android.app.Service;
import android.content.Intent;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class NetWorkService extends Service {
    private NetWorkManager netWorkManager;
    private File pathFile;
    private final String TAG = "NetWorkService";
    private boolean onLive = true;
    private String path = Environment.getExternalStorageDirectory().getPath() + "/SYMA/cache";
    private boolean inUpLoad = false;
    private boolean upLoadResult = false;
    private final int MSG_UPLOAD_SUEECSS = 1;
    private final int MSG_UPLOAD_FAIL = 2;
    private final int MAX = 100;
    private int count = 0;
    private Handler handler = new Handler() { // from class: com.hy.syma.network.NetWorkService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i7 = message.what;
            if (i7 == 1) {
                Log.i("NetWorkService", "MSG_UPLOAD_SUEECSS " + ((Integer) message.obj).intValue());
                if (((Integer) message.obj).intValue() == 200) {
                    NetWorkService.this.upLoadResult = true;
                    NetWorkService.this.count++;
                } else {
                    NetWorkService.this.upLoadResult = false;
                }
            } else if (i7 == 2) {
                Log.i("NetWorkService", "MSG_UPLOAD_FAIL " + message.obj);
                NetWorkService.this.upLoadResult = false;
            }
            NetWorkService.this.inUpLoad = false;
        }
    };
    Thread upLoadThread = new Thread(new Runnable() { // from class: com.hy.syma.network.NetWorkService.2
        @Override // java.lang.Runnable
        public void run() {
            File[] fileArrListFiles;
            while (NetWorkService.this.onLive) {
                Log.i("NetWorkService", "onLive");
                if (NetWorkService.this.pathFile != null && NetWorkService.this.pathFile.exists() && (fileArrListFiles = NetWorkService.this.pathFile.listFiles()) != null) {
                    int length = fileArrListFiles.length - 1;
                    while (true) {
                        if (length < 0) {
                            break;
                        }
                        if (NetWorkService.this.count > 100) {
                            NetWorkService.this.onLive = false;
                            break;
                        }
                        String name = fileArrListFiles[length].getName();
                        if (name.contains(".jpg") || name.contains(".jpeg")) {
                            NetWorkService.this.inUpLoad = true;
                            Log.i("NetWorkService", "upload " + fileArrListFiles[length].getName());
                            String strSubstring = fileArrListFiles[length].getName().substring(2, 3);
                            String strSubstring2 = fileArrListFiles[length].getName().substring(0, 1);
                            try {
                                int i7 = Integer.parseInt(strSubstring);
                                int i8 = Integer.parseInt(strSubstring2);
                                Log.i("NetWorkService", "upload sight:" + i8 + "; gesture:" + i7);
                                if (i7 == 7) {
                                    i7 = 10087;
                                } else if (i7 == 8) {
                                    i7 = 10088;
                                } else if (i7 == 9) {
                                    i7 = 10091;
                                }
                                NetWorkService.this.netWorkManager.uploadFile(i8, i7, fileArrListFiles[length], 1, 2);
                                while (NetWorkService.this.onLive && NetWorkService.this.inUpLoad) {
                                    try {
                                        Thread.sleep(500L);
                                    } catch (InterruptedException e8) {
                                        e8.printStackTrace();
                                    }
                                }
                                if (!NetWorkService.this.onLive || !NetWorkService.this.upLoadResult) {
                                    break;
                                } else {
                                    fileArrListFiles[length].delete();
                                }
                            } catch (Exception e9) {
                                e9.printStackTrace();
                                fileArrListFiles[length].delete();
                            }
                        }
                        length--;
                    }
                }
                try {
                    Thread.sleep(10000L);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
        }
    });

    private void init() {
        File file = new File(this.path);
        this.pathFile = file;
        if (!file.exists()) {
            this.pathFile.mkdir();
        }
        NetWorkManager netWorkManager = new NetWorkManager();
        this.netWorkManager = netWorkManager;
        netWorkManager.setHandler(this.handler);
        this.upLoadThread.start();
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        init();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.onLive = false;
    }
}
