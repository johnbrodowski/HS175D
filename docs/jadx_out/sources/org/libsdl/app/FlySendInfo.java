package org.libsdl.app;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class FlySendInfo {
    public static final int MAX_LWGPS = 13;
    public static final int MAX_SIXTEEN = 16;
    public static final int MAX_TWENTY = 20;
    public static final int TYPE_MASTER = 2;
    public static final int TYPE_NONE = 3;
    public static final int TYPE_PALM = 1;
    private int AutoLand;
    private int AutoTakeoff;
    private int CFMode;
    private int CircleFly;
    int Cruise;
    private int CtrlPanel;
    private int EX;
    private int EY;
    private int Fastup;
    private int FlipMode;
    private int FollowMe;
    private int GoHome;
    private int Goaway;
    private int GpsMode;
    int IMUCor;
    private int LevelCor;
    private int LockUnlock;
    private int MagCor;
    private int PTZ_H;
    private int PTZ_V;
    private int Photo;
    private int PointFly;
    private int SX;
    private int SY;
    private int Stop;
    private int Turnaround;
    private int Video;
    private int VisionFollow;
    private int VisionType;
    private int display;
    private int followDirection;
    private int followType;
    private int speedLevel;
    private int length = 13;
    private int length2 = 17;
    private int length3 = 17;
    private int lengthA9 = 17;
    private int lengthA9_HY = 18;
    private int roll = 128;
    private int pitch = 128;
    private int accelerate = 128;
    private int yaw = 128;
    private int TrimRoll = 32;
    private int TrimPitch = 32;
    private int FastMode = 1;
    private boolean isSetLength = false;
    private byte[] data = new byte[13];
    private byte[] data2 = new byte[17];
    private byte[] data3 = new byte[17];
    private byte[] dataA9 = new byte[17];
    private byte[] dataA9hy = new byte[18];

    public FlySendInfo copyFlySendInfo(FlySendInfo flySendInfo) {
        flySendInfo.setSetLength(this.isSetLength);
        flySendInfo.setLength(this.length);
        return flySendInfo;
    }

    public int getAccelerate() {
        return this.accelerate;
    }

    public int getAutoLand() {
        return this.AutoLand;
    }

    public int getAutoTakeoff() {
        return this.AutoTakeoff;
    }

    public int getCFMode() {
        return this.CFMode;
    }

    public int getCircleFly() {
        return this.CircleFly;
    }

    public int getCruise() {
        return this.Cruise;
    }

    public int getCtrlPanel() {
        return this.CtrlPanel;
    }

    public byte[] getData() {
        return this.data;
    }

    public byte[] getData2() {
        return this.data2;
    }

    public byte[] getData3() {
        return this.data3;
    }

    public byte[] getDataA9() {
        return this.dataA9;
    }

    public byte[] getDataA9hy() {
        return this.dataA9hy;
    }

    public int getDisplay() {
        return this.display;
    }

    public int getEX() {
        return this.EX;
    }

    public int getEY() {
        return this.EY;
    }

    public int getFastMode() {
        return this.FastMode;
    }

    public int getFastup() {
        return this.Fastup;
    }

    public int getFlipMode() {
        return this.FlipMode;
    }

    public int getFollowDirection() {
        return this.followDirection;
    }

    public int getFollowMe() {
        return this.FollowMe;
    }

    public int getFollowType() {
        return this.followType;
    }

    public int getGoHome() {
        return this.GoHome;
    }

    public int getGoaway() {
        return this.Goaway;
    }

    public int getGpsMode() {
        return this.GpsMode;
    }

    public int getIMUCor() {
        return this.IMUCor;
    }

    public int getLength() {
        return this.length;
    }

    public int getLength2() {
        return this.length2;
    }

    public int getLength3() {
        return this.length3;
    }

    public int getLevelCor() {
        return this.LevelCor;
    }

    public int getLockUnlock() {
        return this.LockUnlock;
    }

    public int getMagCor() {
        return this.MagCor;
    }

    public int getPTZ_H() {
        return this.PTZ_H;
    }

    public int getPTZ_V() {
        return this.PTZ_V;
    }

    public int getPhoto() {
        return this.Photo;
    }

    public int getPitch() {
        return this.pitch;
    }

    public int getPointFly() {
        return this.PointFly;
    }

    public int getRoll() {
        return this.roll;
    }

    public int getSX() {
        return this.SX;
    }

    public int getSY() {
        return this.SY;
    }

    public int getSpeedLevel() {
        return this.speedLevel;
    }

    public int getStop() {
        return this.Stop;
    }

    public int getTrimPitch() {
        return this.TrimPitch;
    }

    public int getTrimRoll() {
        return this.TrimRoll;
    }

    public int getTurnaround() {
        return this.Turnaround;
    }

    public int getVideo() {
        return this.Video;
    }

    public int getVisionFollow() {
        return this.VisionFollow;
    }

    public int getVisionType() {
        return this.VisionType;
    }

    public int getYaw() {
        return this.yaw;
    }

    public boolean isSetLength() {
        return this.isSetLength;
    }

    public void setAccelerate(int i7) {
        if (i7 == 256) {
            i7 = 255;
        }
        this.accelerate = i7;
    }

    public void setAutoLand(int i7) {
        this.AutoLand = i7;
    }

    public void setAutoTakeoff(int i7) {
        this.AutoTakeoff = i7;
    }

    public void setCFMode(int i7) {
        this.CFMode = i7;
    }

    public void setCircleFly(int i7) {
        this.CircleFly = i7;
    }

    public void setCruise(int i7) {
        this.Cruise = i7;
    }

    public void setCtrlPanel(int i7) {
        this.CtrlPanel = i7;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setData2(byte[] bArr) {
        this.data2 = bArr;
    }

    public void setData3(byte[] bArr) {
        this.data3 = bArr;
    }

    public void setDataA9(byte[] bArr) {
        this.dataA9 = bArr;
    }

    public void setDataA9hy(byte[] bArr) {
        this.dataA9hy = bArr;
    }

    public void setDisplay(int i7) {
        this.display = i7;
    }

    public void setEX(int i7) {
        this.EX = i7;
    }

    public void setEY(int i7) {
        this.EY = i7;
    }

    public void setFastMode(int i7) {
        this.FastMode = i7;
    }

    public void setFastup(int i7) {
        this.Fastup = i7;
    }

    public void setFlipMode(int i7) {
        this.FlipMode = i7;
    }

    public void setFollowDirection(int i7) {
        this.followDirection = i7;
    }

    public void setFollowMe(int i7) {
        this.FollowMe = i7;
    }

    public void setFollowType(int i7) {
        this.followType = i7;
    }

    public void setGoHome(int i7) {
        this.GoHome = i7;
    }

    public void setGoaway(int i7) {
        this.Goaway = i7;
    }

    public void setGpsMode(int i7) {
        this.GpsMode = i7;
    }

    public void setIMUCor(int i7) {
        this.IMUCor = i7;
    }

    public void setLength(int i7) {
        this.length = i7;
    }

    public void setLength2(int i7) {
        this.length2 = i7;
    }

    public void setLength3(int i7) {
        this.length3 = i7;
    }

    public void setLevelCor(int i7) {
        this.LevelCor = i7;
    }

    public void setLockUnlock(int i7) {
        this.LockUnlock = i7;
    }

    public void setMagCor(int i7) {
        this.MagCor = i7;
    }

    public void setNextSpeedLevel() {
        int i7 = this.speedLevel;
        if (i7 == 0) {
            this.speedLevel = 1;
        } else if (i7 == 1) {
            this.speedLevel = 2;
        } else {
            if (i7 != 2) {
                return;
            }
            this.speedLevel = 0;
        }
    }

    public void setPTZ_H(int i7) {
        this.PTZ_H = i7;
    }

    public void setPTZ_V(int i7) {
        this.PTZ_V = i7;
    }

    public void setPhoto(int i7) {
        this.Photo = i7;
    }

    public void setPitch(int i7) {
        if (i7 == 256) {
            i7 = 255;
        }
        this.pitch = i7;
    }

    public void setPointFly(int i7) {
        this.PointFly = i7;
    }

    public void setRoll(int i7) {
        if (i7 == 256) {
            i7 = 255;
        }
        this.roll = i7;
    }

    public void setSX(int i7) {
        this.SX = i7;
    }

    public void setSY(int i7) {
        this.SY = i7;
    }

    public void setSetLength(boolean z7) {
        this.isSetLength = z7;
    }

    public void setSpeedLevel(int i7) {
        this.speedLevel = i7;
    }

    public void setStop(int i7) {
        this.Stop = i7;
    }

    public void setTrimPitch(int i7) {
        this.TrimPitch = i7;
    }

    public void setTrimRoll(int i7) {
        this.TrimRoll = i7;
    }

    public void setTurnaround(int i7) {
        this.Turnaround = i7;
    }

    public void setVideo(int i7) {
        this.Video = i7;
    }

    public void setVisionFollow(int i7) {
        this.VisionFollow = i7;
    }

    public void setVisionType(int i7) {
        this.VisionType = i7;
    }

    public void setYaw(int i7) {
        if (i7 == 256) {
            i7 = 255;
        }
        this.yaw = i7;
    }

    public String toString() {
        return "FlySendInfo{speedLevel=" + this.speedLevel + ", data=" + Arrays.toString(this.data) + ", data2=" + Arrays.toString(this.data2) + ", data3=" + Arrays.toString(this.data3) + ", dataA9=" + Arrays.toString(this.dataA9) + ", length=" + this.length + ", length2=" + this.length2 + ", length3=" + this.length3 + ", lengthA9=" + this.lengthA9 + ", followType=" + this.followType + ", followDirection=" + this.followDirection + ", roll=" + this.roll + ", pitch=" + this.pitch + ", accelerate=" + this.accelerate + ", yaw=" + this.yaw + ", TrimRoll=" + this.TrimRoll + ", TrimPitch=" + this.TrimPitch + ", FastMode=" + this.FastMode + ", CFMode=" + this.CFMode + ", FlipMode=" + this.FlipMode + ", GpsMode=" + this.GpsMode + ", LevelCor=" + this.LevelCor + ", MagCor=" + this.MagCor + ", LockUnlock=" + this.LockUnlock + ", AutoTakeoff=" + this.AutoTakeoff + ", AutoLand=" + this.AutoLand + ", GoHome=" + this.GoHome + ", Stop=" + this.Stop + ", FollowMe=" + this.FollowMe + ", CircleFly=" + this.CircleFly + ", PointFly=" + this.PointFly + ", Photo=" + this.Photo + ", Video=" + this.Video + ", PTZ_H=" + this.PTZ_H + ", PTZ_V=" + this.PTZ_V + ", CtrlPanel=" + this.CtrlPanel + ", display=" + this.display + ", VisionFollow=" + this.VisionFollow + ", Goaway=" + this.Goaway + ", Turnaround=" + this.Turnaround + ", Fastup=" + this.Fastup + ", VisionType=" + this.VisionType + ", SX=" + this.SX + ", SY=" + this.SY + ", EX=" + this.EX + ", EY=" + this.EY + ", isSetLength=" + this.isSetLength + '}';
    }
}
