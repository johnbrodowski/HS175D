package com.lgProLib;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class lgPro {
    public static final String GdMapPath;
    public static final String LcPicPath;
    public static final String LcRecPath;
    public static final String LocalPath;
    public static final String SdCarPath;
    public static final String TAG = "lgPro";
    private long lgCntx;
    public Callback Interface = null;
    public int CntCycleMs = 500;
    public int CntTimeMs = 700;
    public int RecvOutTms = 4000;
    public int ListCount = 0;
    public int DecodeType = 0;
    public int APVolume = 100;
    public int ACVolume = 100;
    public int AStCapture = 0;
    public int AStRecType = 0;
    public int AutoPower = 1;
    public int FThuSuffix = 1;
    public int EnBroadcast = 0;
    private long times = 0;
    public lgDevInFo mDevInFo = null;
    public lgHwInFo mHwInFo = null;
    public lgBroadCast mBcInFo = null;
    public final List<lgFileItem> mFileList = new ArrayList();
    public lgFrameInFo lastFrame = null;
    public final lgStrSet mStreamCfig = new lgStrSet();
    private final MyHandler mHandler = new MyHandler();

    public interface Callback {
        void onBoradCastCbk(lgPro lgpro, lgBroadCast lgbroadcast);

        void onCaptureCbk(lgPro lgpro, int i7, String str);

        void onCfgCbk(lgPro lgpro, int i7, int i8, String str);

        void onCntStateCbk(lgPro lgpro, int i7);

        void onDevInFoCbk(lgPro lgpro, lgDevInFo lgdevinfo);

        void onDlStateCbk(lgPro lgpro, int i7, lgDlState lgdlstate);

        void onFileListCbk(lgPro lgpro, int i7, int i8, lgFileItem[] lgfileitemArr);

        void onHwInFoCbk(lgPro lgpro, lgHwInFo lghwinfo);

        void onSrlDataCbk(lgPro lgpro, byte[] bArr);

        void onStreamCbk(lgPro lgpro, lgFrameInFo lgframeinfo);
    }

    private static class MyHandler extends Handler {
        private static final String BundleBufKey = "lxBuf[]";
        private static final int elgBoradCast = 19;
        private static final int elgCapture = 18;
        private static final int elgCfg = 12;
        private static final int elgCntState = 10;
        private static final int elgDevInFo = 13;
        private static final int elgDlState = 15;
        private static final int elgFileList = 14;
        private static final int elgHwInFo = 16;
        private static final int elgSrlData = 17;
        private static final int elgStream = 11;
        private WeakReference<lgPro> mPro;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            lgPro lgpro = this.mPro.get();
            if (lgpro == null || message == null) {
                return;
            }
            Bundle data = message.getData();
            if (data != null) {
                data.getByteArray(BundleBufKey);
            }
            switch (message.what) {
                case 10:
                    Callback callback = lgpro.Interface;
                    if (callback != null) {
                        callback.onCntStateCbk(lgpro, message.arg1);
                    }
                    break;
                case 11:
                    Callback callback2 = lgpro.Interface;
                    if (callback2 != null) {
                        callback2.onStreamCbk(lgpro, (lgFrameInFo) message.obj);
                    }
                    break;
                case 12:
                    Callback callback3 = lgpro.Interface;
                    if (callback3 != null) {
                        callback3.onCfgCbk(lgpro, message.arg1, message.arg2, (String) message.obj);
                    }
                    break;
                case 13:
                    Callback callback4 = lgpro.Interface;
                    if (callback4 != null) {
                        callback4.onDevInFoCbk(lgpro, (lgDevInFo) message.obj);
                    }
                    break;
                case 14:
                    Callback callback5 = lgpro.Interface;
                    if (callback5 != null) {
                        callback5.onFileListCbk(lgpro, message.arg1, message.arg2, (lgFileItem[]) message.obj);
                    }
                    break;
                case 15:
                    Callback callback6 = lgpro.Interface;
                    if (callback6 != null) {
                        callback6.onDlStateCbk(lgpro, message.arg1, (lgDlState) message.obj);
                    }
                    break;
                case 16:
                    Callback callback7 = lgpro.Interface;
                    if (callback7 != null) {
                        callback7.onHwInFoCbk(lgpro, (lgHwInFo) message.obj);
                    }
                    break;
                case 17:
                    Callback callback8 = lgpro.Interface;
                    if (callback8 != null) {
                        callback8.onSrlDataCbk(lgpro, (byte[]) message.obj);
                    }
                    break;
                case 18:
                    Callback callback9 = lgpro.Interface;
                    if (callback9 != null) {
                        callback9.onCaptureCbk(lgpro, message.arg1, (String) message.obj);
                    }
                    break;
                case 19:
                    Callback callback10 = lgpro.Interface;
                    if (callback10 != null) {
                        callback10.onBoradCastCbk(lgpro, (lgBroadCast) message.obj);
                    }
                    break;
            }
        }

        public void lxSendMessage(int i7, int i8, int i9, Object obj, byte[] bArr) {
            Message message = new Message();
            message.what = i7;
            message.arg1 = i8;
            message.arg2 = i9;
            message.obj = obj;
            if (bArr != null && bArr.length > 0) {
                Bundle bundle = new Bundle();
                bundle.putByteArray(BundleBufKey, bArr);
                message.setData(bundle);
            }
            message.setData(new Bundle());
            sendMessage(message);
        }

        private MyHandler(lgPro lgpro) {
            this.mPro = null;
            this.mPro = new WeakReference<>(lgpro);
        }
    }

    public static class lgBroadCast {
        public int IpAdrr;
        public String Name;

        @NonNull
        public String toString() {
            return String.format(Locale.ENGLISH, "IP地址：%s,", Integer.toHexString(this.IpAdrr));
        }
    }

    public static class lgDevInFo {
        public boolean AppCtrlSt;
        public int BatVal;
        public int Chroma;
        public boolean DevCtrlSt;
        public int DevTemp;
        public boolean IsCover;
        public boolean IsFull;
        public boolean IsOnline;
        public int RecSubTms;
        public long SdCap;
        public long SdUse;
        public int WiFiLevel;

        @NonNull
        public String toString() {
            return String.format(Locale.ENGLISH, "logDevInFo: SdCap:(%d/%d)  RecSubTms:%d  IsOnline:%d IsFull:%d IsCover:%d DevCtrlSt:%d AppCtrlSt:%d WiFiLevel:%d,DevTmep:%d,Chroma:%d,BatVal:%d", Long.valueOf(this.SdCap), Long.valueOf(this.SdUse), Integer.valueOf(this.RecSubTms), Integer.valueOf(this.IsOnline ? 1 : 0), Integer.valueOf(this.IsFull ? 1 : 0), Integer.valueOf(this.IsCover ? 1 : 0), Integer.valueOf(this.DevCtrlSt ? 1 : 0), Integer.valueOf(this.AppCtrlSt ? 1 : 0), Integer.valueOf(this.WiFiLevel), Integer.valueOf(this.DevTemp), Integer.valueOf(this.Chroma), Integer.valueOf(this.BatVal));
        }
    }

    public static class lgDlState {
        public int FType;
        public boolean IsContinue;
        public int Len;
        public String Name;
        public long Offset;
        public int PkgType;
        public long Receive;
        public long Size;

        @NonNull
        public String toString() {
            return String.format(Locale.ENGLISH, "文件:%-15s 大小:%8d/%-8d  FileType:%d  PkgType:%d", this.Name, Boolean.valueOf(this.IsContinue), Integer.valueOf(this.Len), Long.valueOf(this.Offset), Long.valueOf(this.Receive), Long.valueOf(this.Size), Integer.valueOf(this.FType), Integer.valueOf(this.PkgType));
        }
    }

    public static class lgExtendCfg {
        public static int eSetState = 131072;
        public static int eSupState = 65536;
        public static String keyCmd = "cmd";
        public static String keyData = "data";
        public static String keyRealtimeSet = "RealtimeSet";
        public static String keyResult = "result";

        public static int getKId() {
            return lgPro.ntvExtendCfgId();
        }

        public static String getSetCmdData(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, str2);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(keyCmd, eSetState);
                jSONObject2.put(keyData, jSONObject);
                return jSONObject2.toString();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static class lgFileItem {
        public int FType;
        public String Name;
        public long Size;

        @NonNull
        public String toString() {
            return String.format(Locale.ENGLISH, "lgFileItem { FType:%-2d  Size:%-10d Name:%s }", Integer.valueOf(this.FType), Long.valueOf(this.Size), this.Name);
        }
    }

    public static class lgFrameInFo {
        private static final String[] FtypeStr = {"h264", "jpeg", "yuv420", "h265", "未知"};
        private static final String[] StypeStr = {"实时", "点播", "未知"};
        public long DisplayMs;
        public byte[] FrameBuf;
        public int FrameNum;
        public int FrameRate;
        public int FrameType;
        public byte[] GyroData;
        public int H;
        public long Pts;
        public int RecTimes;
        public int StType;
        public int UserId;
        public int W;

        @NonNull
        public String toString() {
            int length = this.StType;
            if (length < 0 || length >= StypeStr.length) {
                length = StypeStr.length - 1;
            }
            int length2 = this.FrameType;
            if (length2 < 0 || length2 >= FtypeStr.length) {
                length2 = FtypeStr.length - 1;
            }
            Locale locale = Locale.ENGLISH;
            Integer numValueOf = Integer.valueOf(this.W);
            Integer numValueOf2 = Integer.valueOf(this.H);
            String str = StypeStr[length];
            String str2 = FtypeStr[length2];
            Integer numValueOf3 = Integer.valueOf(this.RecTimes);
            Integer numValueOf4 = Integer.valueOf(this.FrameNum);
            byte[] bArr = this.FrameBuf;
            return String.format(locale, "lxFrameInFo: %dx%d %2s %-6s %-4d %-6d  %d  %d", numValueOf, numValueOf2, str, str2, numValueOf3, numValueOf4, Integer.valueOf(bArr == null ? 0 : bArr.length), Long.valueOf(this.Pts));
        }
    }

    public static class lgHwInFo {
        public int ChipType;
        public int DefRltIdx;
        public int FmtVer;
        public int PtlVer;
        public int[] RltList;
        public boolean bEye;
        public boolean bFollow;
        public boolean bGyro;
        public boolean bMIC;
        public boolean bMirror;
        public boolean bSPK;
        public boolean bSdCar;

        @NonNull
        public String toString() {
            StringBuilder sb = new StringBuilder();
            int[] iArr = this.RltList;
            if (iArr != null) {
                for (int i7 : iArr) {
                    sb.append((i7 & 65535) + "x" + ((i7 >> 16) & 65535) + " ");
                }
            }
            Locale locale = Locale.ENGLISH;
            Integer numValueOf = Integer.valueOf(this.PtlVer);
            Integer numValueOf2 = Integer.valueOf(this.bSdCar ? 1 : 0);
            Integer numValueOf3 = Integer.valueOf(this.bMirror ? 1 : 0);
            Integer numValueOf4 = Integer.valueOf(this.bMIC ? 1 : 0);
            Integer numValueOf5 = Integer.valueOf(this.bSPK ? 1 : 0);
            Integer numValueOf6 = Integer.valueOf(this.bGyro ? 1 : 0);
            Integer numValueOf7 = Integer.valueOf(this.bFollow ? 1 : 0);
            Integer numValueOf8 = Integer.valueOf(this.bEye ? 1 : 0);
            Integer numValueOf9 = Integer.valueOf(this.ChipType);
            Integer numValueOf10 = Integer.valueOf(this.FmtVer);
            Integer numValueOf11 = Integer.valueOf(this.DefRltIdx);
            int[] iArr2 = this.RltList;
            return String.format(locale, "lgHwInFo: PtlVer:0x%x bSdCar:%d bMirror:%d bMIC:%d bSPK:%d bGyro:%d bFollow:%d bEye:%d ChipType:%d FmtVer:%d DefRltInx:%d(%d) RltList:%s", numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, numValueOf10, numValueOf11, Integer.valueOf(iArr2 != null ? iArr2.length : 0), sb);
        }
    }

    public static class lgSdCarCfg {
        public static int getKId() {
            return lgPro.ntvSdCarCfgId();
        }

        public static String keyFCover() {
            return lgPro.ntvkeySdFCover();
        }

        public static String keyImgFmt() {
            return lgPro.ntvkeySdImgFmt();
        }

        public static String keyRecFmt() {
            return lgPro.ntvkeySdRecFmt();
        }

        public static String keyRecTime() {
            return lgPro.ntvkeySdRecTime();
        }
    }

    public static class lgSerialPort {
        public static int getKId() {
            return lgPro.ntvSrlCfgId();
        }

        public static String keyBaudrate() {
            return lgPro.ntvkeySpBaudrate();
        }

        public static String keyDataBit() {
            return lgPro.ntvkeySpDataBit();
        }

        public static String keyParity() {
            return lgPro.ntvkeySpParity();
        }

        public static String keyStop() {
            return lgPro.ntvkeySpStop();
        }
    }

    public static class lgStrCtl {
        public static int getKId() {
            return lgPro.ntvStrCtlId();
        }

        public static String keyIndex() {
            return lgPro.ntvkeyStIndex();
        }
    }

    public static class lgStrSet {
        public static final int vlBitrate0_5M = 512;
        public static final int vlBitrate1M = 1024;
        public static final int vlBitrate2M = 2048;
        public int StBrightness;
        public int StContrasts;
        public int StCurRltIdx;
        public int StMajorBps;
        public int StMajorFps;
        public int StMajorGop;
        public int StMinorBps;
        public int StMinorFps;
        public int StMinorGop;
        public int StMirrorImg;
        public int StSaturation;
        public int StSharpness;

        public static int getKId() {
            return lgPro.ntvStCfgId();
        }

        public static String getSetBitrateCmd(int i7) {
            return getSetCmd(keyMinorBps(), i7);
        }

        public static String getSetBrightnessCmd(int i7) {
            return getSetCmd(keyBrightness(), i7);
        }

        public static String getSetCmd(String str, int i7) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, i7);
                return jSONObject.toString();
            } catch (Exception unused) {
                return null;
            }
        }

        public static String getSetContrastsCmd(int i7) {
            return getSetCmd(keyContrasts(), i7);
        }

        public static String getSetCurRltIdxCmd(int i7) {
            return getSetCmd(keyCurRltIdx(), i7);
        }

        public static String getSetEffect(int i7, int i8, int i9, int i10) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(keyContrasts(), i8);
                jSONObject.put(keySaturation(), i9);
                jSONObject.put(keyBrightness(), i7);
                jSONObject.put(keySharpness(), i10);
                return jSONObject.toString();
            } catch (Exception unused) {
                return null;
            }
        }

        public static String getSetMirrorCmd(int i7) {
            return getSetCmd(keyMirror(), i7);
        }

        public static String getSetSaturationCmd(int i7) {
            return getSetCmd(keySaturation(), i7);
        }

        public static String getSetSharpnessCmd(int i7) {
            return getSetCmd(keySharpness(), i7);
        }

        public static String keyBrightness() {
            return lgPro.ntvkeyStBrightness();
        }

        public static String keyContrasts() {
            return lgPro.ntvkeyStContrasts();
        }

        public static String keyCurRltIdx() {
            return lgPro.ntvkeyStCurRltIdx();
        }

        public static String keyMajorBps() {
            return lgPro.ntvkeyStMajorBps();
        }

        public static String keyMajorFps() {
            return lgPro.ntvkeyStMajorFps();
        }

        public static String keyMajorGop() {
            return lgPro.ntvkeyStMajorGop();
        }

        public static String keyMinorBps() {
            return lgPro.ntvkeyStMinorBps();
        }

        public static String keyMinorFps() {
            return lgPro.ntvkeyStMinorFps();
        }

        public static String keyMinorGop() {
            return lgPro.ntvkeyStMinorGop();
        }

        public static String keyMirror() {
            return lgPro.ntvkeyStMirror();
        }

        public static String keySaturation() {
            return lgPro.ntvkeyStSaturation();
        }

        public static String keySharpness() {
            return lgPro.ntvkeyStSharpness();
        }

        public int parse(String str) {
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(keyCurRltIdx())) {
                    this.StCurRltIdx = jSONObject.getInt(keyCurRltIdx());
                }
                if (jSONObject.has(keyContrasts())) {
                    this.StContrasts = jSONObject.getInt(keyContrasts());
                }
                if (jSONObject.has(keySaturation())) {
                    this.StSaturation = jSONObject.getInt(keySaturation());
                }
                if (jSONObject.has(keyBrightness())) {
                    this.StBrightness = jSONObject.getInt(keyBrightness());
                }
                if (jSONObject.has(keySharpness())) {
                    this.StSharpness = jSONObject.getInt(keySharpness());
                }
                if (jSONObject.has(keyMirror())) {
                    this.StMirrorImg = jSONObject.getInt(keyMirror());
                }
                if (jSONObject.has(keyMajorBps())) {
                    this.StMajorBps = jSONObject.getInt(keyMajorBps());
                }
                if (jSONObject.has(keyMinorBps())) {
                    this.StMinorBps = jSONObject.getInt(keyMinorBps());
                }
                if (jSONObject.has(keyMajorGop())) {
                    this.StMajorGop = jSONObject.getInt(keyMajorGop());
                }
                if (jSONObject.has(keyMinorGop())) {
                    this.StMinorGop = jSONObject.getInt(keyMinorGop());
                }
                if (jSONObject.has(keyMajorFps())) {
                    this.StMajorFps = jSONObject.getInt(keyMajorFps());
                }
                if (jSONObject.has(keyMinorFps())) {
                    this.StMinorFps = jSONObject.getInt(keyMinorFps());
                }
                Log.w(lgPro.TAG, "mStreamCfig: " + toString());
                return 0;
            } catch (Exception e8) {
                e8.printStackTrace();
                return -2;
            }
        }

        public String toString() {
            return String.format(Locale.ENGLISH, "StCurRltIdx  = %d\nStContrasts  = %d\nStSaturation = %d\nStBrightness = %d\nStSharpness  = %d\nStMirrorImg  = %d\nStMajorBps   = %d\nStMinorBps   = %d\nStMajorGop   = %d\nStMinorGop   = %d\nStMajorFps   = %d\nStMinorFps   = %d", Integer.valueOf(this.StCurRltIdx), Integer.valueOf(this.StContrasts), Integer.valueOf(this.StSaturation), Integer.valueOf(this.StBrightness), Integer.valueOf(this.StSharpness), Integer.valueOf(this.StMirrorImg), Integer.valueOf(this.StMajorBps), Integer.valueOf(this.StMinorBps), Integer.valueOf(this.StMajorGop), Integer.valueOf(this.StMinorGop), Integer.valueOf(this.StMajorFps), Integer.valueOf(this.StMinorFps));
        }
    }

    public static class lgWiFi {
        public static int getKId() {
            return lgPro.ntvWiFiCfgId();
        }

        public static String keyApPwd() {
            return lgPro.ntvkeyWiFiApPwd();
        }

        public static String keyApSsid() {
            return lgPro.ntvkeyWiFiApSsid();
        }

        public static String keyChannel() {
            return lgPro.ntvkeyWiFiChannel();
        }

        public static String keyMode() {
            return lgPro.ntvkeyWiFiMode();
        }

        public static String keyPower() {
            return lgPro.ntvkeyWiFiPower();
        }

        public static String keyStPwd() {
            return lgPro.ntvkeyWiFiStPwd();
        }

        public static String keyStSsid() {
            return lgPro.ntvkeyWiFiStSsid();
        }
    }

    static {
        System.loadLibrary("lxffmpeg");
        System.loadLibrary(TAG);
        LcPicPath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + TAG + "/LcPic/";
        LcRecPath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + TAG + "/LcRec/";
        LocalPath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + TAG + "/Local/";
        SdCarPath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + TAG + "/SdCar/";
        GdMapPath = Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + TAG + "/Map/";
    }

    public lgPro(String str) {
        this.lgCntx = 0L;
        createDir(LcPicPath);
        createDir(LcRecPath);
        createDir(LocalPath);
        this.lgCntx = ntvCreate(str);
    }

    public static String GetEidInFo(int i7) {
        return String.format(Locale.ENGLISH, "0x%08x:%s", Integer.valueOf(i7), ntvGetEidInFo(i7));
    }

    public static native long SystemTimeMs();

    public static int checkFileExists(String str) {
        return ntvCheckFileExists(str);
    }

    public static boolean createDir(String str) {
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            str = str + str2;
        }
        File file = new File(str);
        Log.d(TAG, "direxists: " + file.exists() + "  ");
        if (file.exists()) {
            if (file.isDirectory()) {
                return false;
            }
            boolean zDelete = file.delete();
            StringBuilder sb = new StringBuilder();
            sb.append("deleteDir: ");
            sb.append(zDelete ? "成功" : "失败");
            sb.append(" ");
            sb.append(str);
            Log.i(TAG, sb.toString());
        }
        boolean zMkdirs = file.mkdirs();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("createDir: ");
        sb2.append(zMkdirs ? "成功" : "失败");
        sb2.append(" ");
        sb2.append(str);
        Log.i(TAG, sb2.toString());
        return zMkdirs;
    }

    public static native int eidBindSocketFail();

    public static native int eidBreakenBkg();

    public static native int eidCJsonDataNull();

    public static native int eidCheckDcError();

    public static native int eidCheckEnError();

    public static native int eidCmdParseEmpty();

    public static native int eidCmdSendFail();

    public static native int eidConnectIng();

    public static native int eidCreateSocketFail();

    public static native int eidDataError();

    public static native int eidDataSizeError();

    public static native int eidDcRelUnEqtRvRel();

    public static native int eidDevUidErr();

    public static native int eidDisconnect();

    public static native int eidDisorderFrame();

    public static native int eidDlFileIdUnEqual();

    public static native int eidDlFileTimeOut();

    public static native int eidDownloadBusy();

    public static native int eidDownloadFree();

    public static native int eidFFmpegError();

    public static native int eidFail();

    public static native int eidFilterFrame();

    public static native int eidInvalidParameter();

    public static native int eidJniAllocObjFail();

    public static native int eidJniGetJClsFail();

    public static native int eidJniGetStrNull();

    public static native int eidJniNewArrayFail();

    public static native int eidLoseFrame();

    public static native int eidMallocFail();

    public static native int eidNetworkUnreachable();

    public static native int eidNewAVFarmeFail();

    public static native int eidNewDirPathFail();

    public static native int eidNewStringUTFFail();

    public static native int eidNewThreadFail();

    public static native int eidNewThuFileFail();

    public static native int eidNotCreateAudioPly();

    public static native int eidNotFindDecoder();

    public static native int eidNotInit();

    public static native int eidNotInitAudioTrack();

    public static native int eidNotPicCapture();

    public static native int eidNullPointer();

    public static native int eidOpenEnodecFail();

    public static native int eidPicCaptureBusy();

    public static native int eidReadFileFail();

    public static native int eidRecCreateFail();

    public static native int eidRecNotStart();

    public static native int eidRecNuSupVFormat();

    public static native int eidRepeatExecution();

    public static native int eidRepeatFrame();

    public static native int eidSocketCntFail();

    public static native int eidSocketCntTimeOut();

    public static native int eidStReceiveWait();

    public static native int eidStopDownload();

    public static native int eidSuccess();

    public static native int eidUdDisPlay();

    public static native int eidUidCheckError();

    public static native int eidUidChecking();

    public static native int eidUidUnCheck();

    public static native int eidUnDefinition();

    public static native int eidUnSupportlogCmdId();

    public static native int eidUnknownAStFormat();

    public static native int eidUnknownAVDType();

    public static native int eidUnknownCmdId();

    public static native int eidUnknownCntState();

    public static native int eidUnknownDecodeType();

    public static native int eidUnknownMarks();

    public static native int eidUnknownSckType();

    public static native int eidUnknownStFormat();

    public static native int eidWaitPicCapture();

    public static String getLCPath(Context context) {
        Log.d(TAG, "getLCPath: " + Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/" + lxConfig.FolderName + "/" + lxConfig.FolderName + "_LC/");
        if (Build.VERSION.SDK_INT < 30) {
            return LocalPath;
        }
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) + "/" + lxConfig.FolderName + "/" + lxConfig.FolderName + "_LC/";
    }

    private void lgBroadCastCbk(lgBroadCast lgbroadcast) {
        if (lgbroadcast == null) {
            return;
        }
        this.mBcInFo = lgbroadcast;
        this.mHandler.lxSendMessage(19, 0, 0, lgbroadcast, null);
        Log.i(TAG, "lgBroadCastCbk:" + lgbroadcast.toString());
    }

    private void lgCaptureCbk(int i7, String str) {
        this.mHandler.lxSendMessage(18, i7, 0, str, null);
    }

    private void lgCfgCbk(int i7, int i8, String str) {
        Log.i(TAG, String.format(Locale.ENGLISH, "lgCfgCbk: State:%s Kid:0x%08x jSon:%s", i7 == 0 ? "0" : String.format(Locale.ENGLISH, "0x%08x", Integer.valueOf(i7)), Integer.valueOf(i8), str == null ? "null" : str));
        if (i7 == 0 && !TextUtils.isEmpty(str) && i8 == lgStrSet.getKId()) {
            this.mStreamCfig.parse(str);
        }
        if (str == null) {
            return;
        }
        try {
            if (i8 == lgSerialPort.getKId()) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(lgSerialPort.keyBaudrate())) {
                    Log.w(TAG, lgSerialPort.keyBaudrate() + ":" + jSONObject.getInt(lgSerialPort.keyBaudrate()));
                }
                if (jSONObject.has(lgSerialPort.keyDataBit())) {
                    Log.w(TAG, lgSerialPort.keyDataBit() + ":" + jSONObject.getInt(lgSerialPort.keyDataBit()));
                }
                if (jSONObject.has(lgSerialPort.keyStop())) {
                    Log.w(TAG, lgSerialPort.keyStop() + ":" + jSONObject.getInt(lgSerialPort.keyStop()));
                }
                if (jSONObject.has(lgSerialPort.keyParity())) {
                    Log.w(TAG, lgSerialPort.keyParity() + ":" + jSONObject.getInt(lgSerialPort.keyParity()));
                }
            }
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        this.mHandler.lxSendMessage(12, i7, i8, str, null);
    }

    private void lgCntStateCbk(int i7) {
        this.mHandler.lxSendMessage(10, i7, 0, null, null);
    }

    private void lgDevInFoCbk(lgDevInFo lgdevinfo) {
        if (lgdevinfo == null) {
            return;
        }
        this.mDevInFo = lgdevinfo;
        this.mHandler.lxSendMessage(13, 0, 0, lgdevinfo, null);
    }

    private void lgDlStateCbk(int i7, lgDlState lgdlstate) {
        if (i7 != 0) {
            String.format(Locale.ENGLISH, "0x%08x", Integer.valueOf(i7));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.times == 0) {
            this.times = jCurrentTimeMillis;
        }
        this.times = jCurrentTimeMillis;
        this.mHandler.lxSendMessage(15, i7, 0, lgdlstate, null);
    }

    private void lgFileListCbk(int i7, int i8, lgFileItem[] lgfileitemArr) {
        Log.w(TAG, String.format(Locale.ENGLISH, "lgFileListCbk: State:0x%x %s  Pkgt:%d  FileList:%d", Integer.valueOf(i7), GetEidInFo(i7), Integer.valueOf(i8), Integer.valueOf(lgfileitemArr == null ? 0 : lgfileitemArr.length)));
        if (lgfileitemArr == null) {
            return;
        }
        if (i7 == 0) {
            synchronized (this.mFileList) {
                if (i8 == 0 || i8 == 3) {
                    this.mFileList.clear();
                }
                this.mFileList.addAll(new ArrayList(Arrays.asList(lgfileitemArr)));
            }
        }
        int length = lgfileitemArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            lgFileItem lgfileitem = lgfileitemArr[i9];
            StringBuilder sb = new StringBuilder();
            sb.append("lgDevInFoCbk:");
            sb.append(lgfileitem == null ? "NULL" : lgfileitem.toString());
            Log.i(TAG, sb.toString());
        }
        this.mHandler.lxSendMessage(14, i7, i8, lgfileitemArr, null);
    }

    private void lgHwInFoCbk(lgHwInFo lghwinfo) {
        if (lghwinfo == null) {
            return;
        }
        this.mHwInFo = lghwinfo;
        Log.i(TAG, "lgHwInFoCbk:" + lghwinfo.toString());
        this.mHandler.lxSendMessage(16, 0, 0, lghwinfo, null);
    }

    private void lgSrlDataCbk(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        this.mHandler.lxSendMessage(17, 0, 0, bArr, null);
        String str = "";
        for (byte b8 : bArr) {
            str = str + String.format(Locale.ENGLISH, "%02x ", Integer.valueOf(b8 & 255));
        }
        Log.i(TAG, String.format(Locale.ENGLISH, "lgSrlDataCbk: [%d] %s", Integer.valueOf(bArr.length), str));
    }

    private void lgStreamCbk(lgFrameInFo lgframeinfo) {
        if (lgframeinfo == null) {
            return;
        }
        this.lastFrame = lgframeinfo;
        this.mHandler.lxSendMessage(11, 0, 0, lgframeinfo, null);
    }

    private native int ntvAStListCount(long j7);

    private native int ntvAppCtrlSt(long j7);

    private native int ntvBadFrameCount(long j7);

    private native int ntvCapture(long j7, int i7, int i8, String str);

    private static native int ntvCheckFileExists(String str);

    private native int ntvCntState(long j7);

    private native int ntvConnectInt(long j7, int i7);

    private native int ntvConnectStr(long j7, String str);

    private native int ntvConnectStr1(long j7, String str, char c8);

    private native long ntvCreate(String str);

    private native int ntvDataForward(long j7, byte[] bArr, int i7);

    private native int ntvDestroy(long j7);

    private native int ntvDevCtlRoot(long j7, boolean z7);

    private native int ntvDevCtrlSt(long j7);

    private native int ntvDevReboot(long j7);

    private native int ntvDevReset(long j7);

    private native int ntvDevShutdown(long j7);

    private native int ntvDevUid(long j7);

    private native int ntvDisConnect(long j7);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int ntvExtendCfgId();

    private native int ntvForceIDRCount(long j7);

    private native int ntvGetCfg(long j7, int i7);

    private static native String ntvGetEidInFo(int i7);

    private native int ntvGetSdDir(long j7, int i7);

    private native int ntvPlayState(long j7);

    private native int ntvReConnect(long j7);

    private native int ntvRecH264(long j7, byte[] bArr, long j8, int i7);

    private native int ntvRecModel(long j7);

    private native int ntvRecSpsPps(long j7, byte[] bArr, byte[] bArr2);

    private native int ntvRecStart(long j7, boolean z7, String str);

    private native int ntvRecState(long j7);

    private native int ntvRecStop(long j7);

    private native long ntvRecTimes(long j7);

    private native int ntvSdCamCap(long j7, int i7);

    private native int ntvSdCapture(long j7, int i7);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int ntvSdCarCfgId();

    private native int ntvSdDlStart(long j7, int i7, String str, String str2, long j8);

    private native int ntvSdDlStop(long j7);

    private native int ntvSdFileDel(long j7, int i7, String str);

    private native int ntvSdFormat(long j7);

    private native int ntvSdRecode(long j7, boolean z7);

    private native int ntvSdVodPause(long j7, boolean z7);

    private native int ntvSdVodSeek(long j7, long j8);

    private native int ntvSdVodStart(long j7, String str);

    private native int ntvSdVodStop(long j7);

    private native int ntvSetACpt(long j7, boolean z7);

    private native int ntvSetCfg(long j7, int i7, String str);

    private native int ntvSetCptEmpty(long j7, boolean z7);

    private native int ntvSetDev(long j7);

    private native int ntvSlRecStart(long j7, int i7, int i8, boolean z7, String str, int i9);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int ntvSrlCfgId();

    /* JADX INFO: Access modifiers changed from: private */
    public static native int ntvStCfgId();

    private native int ntvStPlay(long j7, int i7);

    private native int ntvStRecvFps(long j7);

    private native int ntvStState(long j7);

    private native int ntvStStop(long j7);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int ntvStrCtlId();

    private native int ntvUpDataFw(long j7, byte[] bArr, int i7, int i8);

    private native int ntvVStListCount(long j7);

    private native int ntvVideoPlayFps(long j7);

    private native int ntvVideoRecvFps(long j7);

    /* JADX INFO: Access modifiers changed from: private */
    public static native int ntvWiFiCfgId();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeySdFCover();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeySdImgFmt();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeySdRecFmt();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeySdRecTime();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeySpBaudrate();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeySpDataBit();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeySpParity();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeySpStop();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStBrightness();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStContrasts();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStCurRltIdx();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStIndex();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStMajorBps();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStMajorFps();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStMajorGop();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStMinorBps();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStMinorFps();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStMinorGop();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStMirror();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStSaturation();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyStSharpness();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyWiFiApPwd();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyWiFiApSsid();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyWiFiChannel();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyWiFiMode();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyWiFiPower();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyWiFiStPwd();

    /* JADX INFO: Access modifiers changed from: private */
    public static native String ntvkeyWiFiStSsid();

    public int AStListCount() {
        return ntvAStListCount(this.lgCntx);
    }

    public int AppCtrlSt() {
        return ntvAppCtrlSt(this.lgCntx);
    }

    public int BadFrameCount() {
        return ntvBadFrameCount(this.lgCntx);
    }

    public void C2JavaByMap() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("xxh", "xxh1");
            jSONObject.put("xxg", 123);
            jSONObject.put("xxs", 12.2d);
            jSONObject.put("xxn", "");
        } catch (JSONException e8) {
            e8.printStackTrace();
        }
        String string = jSONObject.toString();
        Log.i(TAG, "json2StrByMap: " + string);
        try {
            JSONObject jSONObject2 = new JSONObject(string);
            if (jSONObject2.has("xxh")) {
                Log.w(TAG, "xxh:" + jSONObject2.getString("xxh"));
            }
            if (jSONObject2.has("xxg")) {
                Log.w(TAG, "xxg:" + jSONObject2.getInt("xxg"));
            }
            if (jSONObject2.has("xxs")) {
                Log.w(TAG, "xxs:" + jSONObject2.getDouble("xxs"));
            }
            if (jSONObject2.has("xxn")) {
                Log.w(TAG, "xxn:" + jSONObject2.getString("xxn"));
            }
            if (!jSONObject2.has("xdn")) {
                Log.w(TAG, "xdn:没有");
                return;
            }
            Log.w(TAG, "xdn:" + jSONObject2.getString("xdn"));
        } catch (JSONException e9) {
            e9.printStackTrace();
        }
    }

    public int Capture(int i7, int i8, String str) {
        return ntvCapture(this.lgCntx, i7, i8, str);
    }

    public int CntState() {
        return ntvCntState(this.lgCntx);
    }

    public int Connect(int i7) {
        return ntvConnectInt(this.lgCntx, i7);
    }

    public int DataForward(byte[] bArr, int i7) {
        return ntvDataForward(this.lgCntx, bArr, i7);
    }

    public int Destroy() {
        int iNtvDestroy = ntvDestroy(this.lgCntx);
        this.lgCntx = 0L;
        return iNtvDestroy;
    }

    public int DevCtlRoot(boolean z7) {
        return ntvDevCtlRoot(this.lgCntx, z7);
    }

    public int DevCtrlSt() {
        return ntvDevCtrlSt(this.lgCntx);
    }

    public int DevReboot() {
        return ntvDevReboot(this.lgCntx);
    }

    public int DevReset() {
        return ntvDevReset(this.lgCntx);
    }

    public int DevShutdown() {
        return ntvDevShutdown(this.lgCntx);
    }

    public int DevUid() {
        return ntvDevUid(this.lgCntx);
    }

    public int DisConnect() {
        return ntvDisConnect(this.lgCntx);
    }

    public int ForceIDRCount() {
        return ntvForceIDRCount(this.lgCntx);
    }

    public int GetCfg(int i7) {
        return ntvGetCfg(this.lgCntx, i7);
    }

    public int GetExtendCfg(int i7) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(lgExtendCfg.keyCmd, lgExtendCfg.eSupState);
            return SetCfg(lgExtendCfg.getKId(), jSONObject.toString());
        } catch (Exception unused) {
            return -1;
        }
    }

    public int GetSdDir(int i7) {
        return ntvGetSdDir(this.lgCntx, i7);
    }

    public int PlayState() {
        return ntvPlayState(this.lgCntx);
    }

    public int ReConnect() {
        return ntvReConnect(this.lgCntx);
    }

    public int RecH264(byte[] bArr, long j7, int i7) {
        return ntvRecH264(this.lgCntx, bArr, j7, i7);
    }

    public int RecMode() {
        return ntvRecModel(this.lgCntx);
    }

    public int RecSpsPps(byte[] bArr, byte[] bArr2) {
        return ntvRecSpsPps(this.lgCntx, bArr, bArr2);
    }

    public int RecStart(boolean z7, String str) {
        return ntvRecStart(this.lgCntx, z7, str);
    }

    public int RecState() {
        return ntvRecState(this.lgCntx);
    }

    public int RecStop() {
        return ntvRecStop(this.lgCntx);
    }

    public long RecTimes() {
        return ntvRecTimes(this.lgCntx);
    }

    public int SdCamCap(int i7) {
        return ntvSdCamCap(this.lgCntx, i7);
    }

    public int SdCapture(int i7) {
        return ntvSdCapture(this.lgCntx, i7);
    }

    public int SdDlStart(int i7, String str, String str2, long j7) {
        return ntvSdDlStart(this.lgCntx, i7, str, str2, j7);
    }

    public int SdDlStop() {
        return ntvSdDlStop(this.lgCntx);
    }

    public int SdFileDel(int i7, String str) {
        return ntvSdFileDel(this.lgCntx, i7, str);
    }

    public int SdFormat() {
        return ntvSdFormat(this.lgCntx);
    }

    public int SdRecode(boolean z7) {
        return ntvSdRecode(this.lgCntx, z7);
    }

    public int SdVodPause(boolean z7) {
        return ntvSdVodPause(this.lgCntx, z7);
    }

    public int SdVodSeek(long j7) {
        return ntvSdVodSeek(this.lgCntx, j7);
    }

    public int SdVodStart(String str) {
        return ntvSdVodStart(this.lgCntx, str);
    }

    public int SdVodStop() {
        return ntvSdVodStop(this.lgCntx);
    }

    public int SetCfg(int i7, String str) {
        return ntvSetCfg(this.lgCntx, i7, str);
    }

    public int SetDevId() {
        return ntvSetDev(this.lgCntx);
    }

    public int SlRecStart(int i7, int i8, boolean z7, String str, int i9) {
        return ntvSlRecStart(this.lgCntx, i7, i8, z7, str, i9);
    }

    public int StPlay(int i7) {
        return ntvStPlay(this.lgCntx, i7);
    }

    public int StRecvFps() {
        return ntvStRecvFps(this.lgCntx);
    }

    public int StState() {
        return ntvStState(this.lgCntx);
    }

    public int StStop() {
        return ntvStStop(this.lgCntx);
    }

    public int UpDataFw(byte[] bArr, int i7, int i8) {
        return ntvUpDataFw(this.lgCntx, bArr, i7, i8);
    }

    public int VStListCount() {
        return ntvVStListCount(this.lgCntx);
    }

    public int VideoPlayFps() {
        return ntvVideoPlayFps(this.lgCntx);
    }

    public int VideoRecvFps() {
        return ntvVideoRecvFps(this.lgCntx);
    }

    public native String ntvBuildDate();

    public native String ntvVersion();

    public int sdCarIsFull() {
        if (sdCarIsOnline()) {
            return this.mDevInFo.IsFull ? 1 : 0;
        }
        return -1;
    }

    public boolean sdCarIsOnline() {
        lgHwInFo lghwinfo;
        lgDevInFo lgdevinfo;
        return CntState() == 5 && (lghwinfo = this.mHwInFo) != null && lghwinfo.bSdCar && (lgdevinfo = this.mDevInFo) != null && lgdevinfo.IsOnline;
    }

    public int setACpt(boolean z7) {
        return ntvSetACpt(this.lgCntx, z7);
    }

    public int setCptEmpty(boolean z7) {
        return ntvSetCptEmpty(this.lgCntx, z7);
    }

    public int Connect(String str) {
        return ntvConnectStr(this.lgCntx, str);
    }

    public int Connect(String str, char c8) {
        return ntvConnectStr1(this.lgCntx, str, c8);
    }
}
