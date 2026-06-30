package org.libsdl.app;

import java.util.Arrays;
import t4.c;
import t4.c0;

/* JADX INFO: loaded from: classes.dex */
public class FlyReceiveInfo2 {
    int AutoMode;
    int BatPer;
    int BatVal;
    int Bat_extremely_low;
    int DistanceLimit;
    int FarFlySta;
    int GpsQuality;
    int HeighLimt;
    int IMUAccFlag;
    int IsUseLongDis;
    int LongDisMode;
    int Low_bat_land;
    int Low_bat_rtl;
    int MagErr;
    int MagInterference;
    int MagNeedCal;
    int OADis;
    int OASensor;
    int OAWarn;
    int RealDis;
    int RmoteVol;
    int RtlStep;
    int SkyFlySta;
    int SpiralSta;
    int SuperDis;
    int WiFiTestMode;
    int YawRotate;
    int ZoomInOut;
    byte[] data;
    int isInterpolation;
    int isSuperDisAndAlt;
    int UnlockFlowMode = -1;
    int Distance = 0;
    int Height = 0;
    int SportMode = -1;
    int SuperAlt = 1000;

    public int getAutoMode() {
        return this.AutoMode;
    }

    public int getBatPer() {
        return this.BatPer;
    }

    public int getBatVal() {
        return this.BatVal;
    }

    public int getBat_extremely_low() {
        return this.Bat_extremely_low;
    }

    public String getData() {
        return "{ length = " + this.data.length + ", bytes = 0x" + c.b(this.data) + " }";
    }

    public int getDistance() {
        return this.Distance;
    }

    public int getDistanceLimit() {
        return this.DistanceLimit;
    }

    public int getFarFlySta() {
        return this.FarFlySta;
    }

    public int getGpsQuality() {
        return this.GpsQuality;
    }

    public int getHeighLimt() {
        return this.HeighLimt;
    }

    public int getHeight() {
        return this.Height;
    }

    public String getID() {
        return c0.d(System.currentTimeMillis()) + " - Log ID:" + c.a(this.data[1]);
    }

    public int getIMUAccFlag() {
        return this.IMUAccFlag;
    }

    public int getIsInterpolation() {
        return this.isInterpolation;
    }

    public int getIsSuperDisAndAlt() {
        return this.isSuperDisAndAlt;
    }

    public int getIsUseLongDis() {
        return this.IsUseLongDis;
    }

    public int getLongDisMode() {
        return this.LongDisMode;
    }

    public int getLow_bat_land() {
        return this.Low_bat_land;
    }

    public int getLow_bat_rtl() {
        return this.Low_bat_rtl;
    }

    public int getMagErr() {
        return this.MagErr;
    }

    public int getMagInterference() {
        return this.MagInterference;
    }

    public int getMagNeedCal() {
        return this.MagNeedCal;
    }

    public int getOADis() {
        return this.OADis;
    }

    public int getOASensor() {
        return this.OASensor;
    }

    public int getOAWarn() {
        return this.OAWarn;
    }

    public int getRealDis() {
        return this.RealDis;
    }

    public int getRmoteVol() {
        return this.RmoteVol;
    }

    public int getRtlStep() {
        return this.RtlStep;
    }

    public int getSkyFlySta() {
        return this.SkyFlySta;
    }

    public int getSpiralSta() {
        return this.SpiralSta;
    }

    public int getSportMode() {
        return this.SportMode;
    }

    public int getSuperAlt() {
        return this.SuperAlt;
    }

    public int getSuperDis() {
        return this.SuperDis;
    }

    public int getUnlockFlowMode() {
        return this.UnlockFlowMode;
    }

    public int getWiFiTestMode() {
        return this.WiFiTestMode;
    }

    public int getYawRotate() {
        return this.YawRotate;
    }

    public int getZoomInOut() {
        return this.ZoomInOut;
    }

    public void setAutoMode(int i7) {
        this.AutoMode = i7;
    }

    public void setBatPer(int i7) {
        this.BatPer = i7;
    }

    public void setBatVal(int i7) {
        this.BatVal = i7;
    }

    public void setBat_extremely_low(int i7) {
        this.Bat_extremely_low = i7;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setDistance(int i7) {
        this.Distance = i7;
    }

    public void setDistanceLimit(int i7) {
        this.DistanceLimit = i7;
    }

    public void setFarFlySta(int i7) {
        this.FarFlySta = i7;
    }

    public void setGpsQuality(int i7) {
        this.GpsQuality = i7;
    }

    public void setHeighLimt(int i7) {
        this.HeighLimt = i7;
    }

    public void setHeight(int i7) {
        this.Height = i7;
    }

    public void setIMUAccFlag(int i7) {
        this.IMUAccFlag = i7;
    }

    public void setIsInterpolation(int i7) {
        this.isInterpolation = i7;
    }

    public void setIsSuperDisAndAlt(int i7) {
        this.isSuperDisAndAlt = i7;
    }

    public void setIsUseLongDis(int i7) {
        this.IsUseLongDis = i7;
    }

    public void setLongDisMode(int i7) {
        this.LongDisMode = i7;
    }

    public void setLow_bat_land(int i7) {
        this.Low_bat_land = i7;
    }

    public void setLow_bat_rtl(int i7) {
        this.Low_bat_rtl = i7;
    }

    public void setMagErr(int i7) {
        this.MagErr = i7;
    }

    public void setMagInterference(int i7) {
        this.MagInterference = i7;
    }

    public void setMagNeedCal(int i7) {
        this.MagNeedCal = i7;
    }

    public void setOADis(int i7) {
        this.OADis = i7;
    }

    public void setOASensor(int i7) {
        this.OASensor = i7;
    }

    public void setOAWarn(int i7) {
        this.OAWarn = i7;
    }

    public void setRealDis(int i7) {
        this.RealDis = i7;
    }

    public void setRmoteVol(int i7) {
        this.RmoteVol = i7;
    }

    public void setRtlStep(int i7) {
        this.RtlStep = i7;
    }

    public void setSkyFlySta(int i7) {
        this.SkyFlySta = i7;
    }

    public void setSpiralSta(int i7) {
        this.SpiralSta = i7;
    }

    public void setSportMode(int i7) {
        this.SportMode = i7;
    }

    public void setSuperAlt(int i7) {
        this.SuperAlt = i7;
    }

    public void setSuperDis(int i7) {
        this.SuperDis = i7;
    }

    public void setUnlockFlowMode(int i7) {
        this.UnlockFlowMode = i7;
    }

    public void setWiFiTestMode(int i7) {
        this.WiFiTestMode = i7;
    }

    public void setYawRotate(int i7) {
        this.YawRotate = i7;
    }

    public void setZoomInOut(int i7) {
        this.ZoomInOut = i7;
    }

    public String toString() {
        return "FlyReceiveInfo2{MagInterference=" + this.MagInterference + ", BatVal=" + this.BatVal + ", GpsQuality=" + this.GpsQuality + ", UnlockFlowMode=" + this.UnlockFlowMode + ", BatPer=" + this.BatPer + ", IsUseLongDis=" + this.IsUseLongDis + ", Distance=" + this.Distance + ", Height=" + this.Height + ", RmoteVol=" + this.RmoteVol + ", IMUAccFlag=" + this.IMUAccFlag + ", YawRotate=" + this.YawRotate + ", MagErr=" + this.MagErr + ", HeighLimt=" + this.HeighLimt + ", DistanceLimit=" + this.DistanceLimit + ", WiFiTestMode=" + this.WiFiTestMode + ", OAWarn=" + this.OAWarn + ", OADis=" + this.OADis + ", MagNeedCal=" + this.MagNeedCal + ", SportMode=" + this.SportMode + ", OASensor=" + this.OASensor + ", ZoomInOut=" + this.ZoomInOut + ", AutoMode=" + this.AutoMode + ", RtlStep=" + this.RtlStep + ", LongDisMode=" + this.LongDisMode + ", SkyFlySta=" + this.SkyFlySta + ", FarFlySta=" + this.FarFlySta + ", SpiralSta=" + this.SpiralSta + ", isSuperDisAndAlt=" + this.isSuperDisAndAlt + ", SuperDis=" + this.SuperDis + ", SuperAlt=" + this.SuperAlt + ", isInterpolation=" + this.isInterpolation + ", RealDis=" + this.RealDis + ", Low_bat_rtl=" + this.Low_bat_rtl + ", Low_bat_land=" + this.Low_bat_land + ", Bat_extremely_low=" + this.Bat_extremely_low + ", data=" + Arrays.toString(this.data) + '}';
    }
}
