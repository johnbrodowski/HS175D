package org.libsdl.app;

import e5.f;
import java.util.Arrays;
import t4.c;
import t4.c0;

/* JADX INFO: loaded from: classes.dex */
public class FlyReceiveHYInfo {
    public static final int FLY_START = 1;
    public static final int FLY_STOP = 0;
    int Armed;
    int AttitudePitch;
    int AttitudeRoll;
    int AttitudeYaw;
    int AutoLand;
    int BaroInitOk;
    int CalibProgress;
    int Camera;
    int CurrOver;
    int FlowInitOk;
    int FlyMode;
    int GaleWarn;
    int GoHomeStatu;
    int GpsFine;
    int GpsInitOk;
    int LandFinish;
    int MagInitOk;
    int PTZadj;
    int Photo;
    int RFFollow;
    int RFval;
    int RcFastMode;
    int Takeoff;
    int TempOver;
    int VideoOn;
    int Yawstick;
    int cameraset;
    public byte[] data;
    int imuCalib;
    int magError;
    int maggus;
    int magstatus;
    int nav_initializing;
    int specialfly;
    int temperature;
    int time_to_go;
    public String hexString = "";
    int InsInitOk = 1;
    int InsCalib = 1;
    int MagXYCalib = 1;
    int MagZCalib = 1;
    int BatVal = 0;
    int LowBat = -1;
    int GpsNum = 0;
    int GpsQuality = 0;
    int mode_gps = -1;
    int UserModel = -1;

    public int getArmed() {
        return this.Armed;
    }

    public int getAttitudePitch() {
        return this.AttitudePitch;
    }

    public int getAttitudeRoll() {
        return this.AttitudeRoll;
    }

    public int getAttitudeYaw() {
        return this.AttitudeYaw;
    }

    public int getAutoLand() {
        return this.AutoLand;
    }

    public int getBaroInitOk() {
        return this.BaroInitOk;
    }

    public int getBatVal() {
        return this.BatVal;
    }

    public int getCalibProgress() {
        return this.CalibProgress;
    }

    public int getCamera() {
        return this.Camera;
    }

    public int getCameraset() {
        return this.cameraset;
    }

    public int getCurrOver() {
        return this.CurrOver;
    }

    public String getData() {
        return "{ length = " + this.data.length + ", bytes = 0x" + c.b(this.data) + " }";
    }

    public int getFlowInitOk() {
        return this.FlowInitOk;
    }

    public int getFlyMode() {
        return this.FlyMode;
    }

    public int getGaleWarn() {
        return this.GaleWarn;
    }

    public int getGoHomeStatu() {
        return this.GoHomeStatu;
    }

    public int getGpsFine() {
        return this.GpsFine;
    }

    public int getGpsInitOk() {
        return this.GpsInitOk;
    }

    public int getGpsNum() {
        return this.GpsNum;
    }

    public int getGpsQuality() {
        return this.GpsQuality;
    }

    public String getHexString() {
        return f.d(this.hexString) ? c.b(this.data) : this.hexString;
    }

    public String getID() {
        return c0.d(System.currentTimeMillis()) + " - Log ID:" + c.a(this.data[1]);
    }

    public int getImuCalib() {
        return this.imuCalib;
    }

    public int getInsCalib() {
        return this.InsCalib;
    }

    public int getInsInitOk() {
        return this.InsInitOk;
    }

    public int getLandFinish() {
        return this.LandFinish;
    }

    public int getLowBat() {
        return this.LowBat;
    }

    public int getMagError() {
        return this.magError;
    }

    public int getMagInitOk() {
        return this.MagInitOk;
    }

    public int getMagXYCalib() {
        return this.MagXYCalib;
    }

    public int getMagZCalib() {
        return this.MagZCalib;
    }

    public int getMaggus() {
        return this.maggus;
    }

    public int getMagstatus() {
        return this.magstatus;
    }

    public int getMode_gps() {
        return this.mode_gps;
    }

    public int getNav_initializing() {
        return this.nav_initializing;
    }

    public int getPTZadj() {
        return this.PTZadj;
    }

    public int getPhoto() {
        return this.Photo;
    }

    public int getRFFollow() {
        return this.RFFollow;
    }

    public int getRFval() {
        return this.RFval;
    }

    public int getRcFastMode() {
        return this.RcFastMode;
    }

    public int getSpecialfly() {
        return this.specialfly;
    }

    public int getTakeoff() {
        return this.Takeoff;
    }

    public int getTempOver() {
        return this.TempOver;
    }

    public int getTemperature() {
        return this.temperature;
    }

    public int getTime_to_go() {
        return this.time_to_go;
    }

    public int getUserModel() {
        return this.UserModel;
    }

    public int getVideoOn() {
        return this.VideoOn;
    }

    public int getYawstick() {
        return this.Yawstick;
    }

    public void setArmed(int i7) {
        this.Armed = i7;
    }

    public void setAttitudePitch(int i7) {
        this.AttitudePitch = i7;
    }

    public void setAttitudeRoll(int i7) {
        this.AttitudeRoll = i7;
    }

    public void setAttitudeYaw(int i7) {
        this.AttitudeYaw = i7;
    }

    public void setAutoLand(int i7) {
        this.AutoLand = i7;
    }

    public void setBaroInitOk(int i7) {
        this.BaroInitOk = i7;
    }

    public void setBatVal(int i7) {
        this.BatVal = i7;
    }

    public void setCalibProgress(int i7) {
        this.CalibProgress = i7;
    }

    public void setCamera(int i7) {
        this.Camera = i7;
    }

    public void setCameraset(int i7) {
        this.cameraset = i7;
    }

    public void setCurrOver(int i7) {
        this.CurrOver = i7;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setFlowInitOk(int i7) {
        this.FlowInitOk = i7;
    }

    public void setFlyMode(int i7) {
        this.FlyMode = i7;
    }

    public void setGaleWarn(int i7) {
        this.GaleWarn = i7;
    }

    public void setGoHomeStatu(int i7) {
        this.GoHomeStatu = i7;
    }

    public void setGpsFine(int i7) {
        this.GpsFine = i7;
    }

    public void setGpsInitOk(int i7) {
        this.GpsInitOk = i7;
    }

    public void setGpsNum(int i7) {
        this.GpsNum = i7;
    }

    public void setGpsQuality(int i7) {
        this.GpsQuality = i7;
    }

    public void setHexString(String str) {
        this.hexString = str;
    }

    public void setImuCalib(int i7) {
        this.imuCalib = i7;
    }

    public void setInsCalib(int i7) {
        this.InsCalib = i7;
    }

    public void setInsInitOk(int i7) {
        this.InsInitOk = i7;
    }

    public void setLandFinish(int i7) {
        this.LandFinish = i7;
    }

    public void setLowBat(int i7) {
        this.LowBat = i7;
    }

    public void setMagError(int i7) {
        this.magError = i7;
    }

    public void setMagInitOk(int i7) {
        this.MagInitOk = i7;
    }

    public void setMagXYCalib(int i7) {
        this.MagXYCalib = i7;
    }

    public void setMagZCalib(int i7) {
        this.MagZCalib = i7;
    }

    public void setMaggus(int i7) {
        this.maggus = i7;
    }

    public void setMagstatus(int i7) {
        this.magstatus = i7;
    }

    public void setMode_gps(int i7) {
        this.mode_gps = i7;
    }

    public void setNav_initializing(int i7) {
        this.nav_initializing = i7;
    }

    public void setPTZadj(int i7) {
        this.PTZadj = i7;
    }

    public void setPhoto(int i7) {
        this.Photo = i7;
    }

    public void setRFFollow(int i7) {
        this.RFFollow = i7;
    }

    public void setRFval(int i7) {
        this.RFval = i7;
    }

    public void setRcFastMode(int i7) {
        this.RcFastMode = i7;
    }

    public void setSpecialfly(int i7) {
        this.specialfly = i7;
    }

    public void setTakeoff(int i7) {
        this.Takeoff = i7;
    }

    public void setTempOver(int i7) {
        this.TempOver = i7;
    }

    public void setTemperature(int i7) {
        this.temperature = i7;
    }

    public void setTime_to_go(int i7) {
        this.time_to_go = i7;
    }

    public void setUserModel(int i7) {
        this.UserModel = i7;
    }

    public void setVideoOn(int i7) {
        this.VideoOn = i7;
    }

    public void setYawstick(int i7) {
        this.Yawstick = i7;
    }

    public String toString() {
        return "FlyReceiveInfo{hexString='" + this.hexString + "', data=" + Arrays.toString(this.data) + ", AttitudeRoll=" + this.AttitudeRoll + ", AttitudePitch=" + this.AttitudePitch + ", AttitudeYaw=" + this.AttitudeYaw + ", InsInitOk=" + this.InsInitOk + ", BaroInitOk=" + this.BaroInitOk + ", MagInitOk=" + this.MagInitOk + ", GpsInitOk=" + this.GpsInitOk + ", FlowInitOk=" + this.FlowInitOk + ", InsCalib=" + this.InsCalib + ", MagXYCalib=" + this.MagXYCalib + ", MagZCalib=" + this.MagZCalib + ", CalibProgress=" + this.CalibProgress + ", BatVal=" + this.BatVal + ", LowBat=" + this.LowBat + ", TempOver=" + this.TempOver + ", CurrOver=" + this.CurrOver + ", Armed=" + this.Armed + ", FlyMode=" + this.FlyMode + ", GoHomeStatu=" + this.GoHomeStatu + ", Photo=" + this.Photo + ", Camera=" + this.Camera + ", VideoOn=" + this.VideoOn + ", Takeoff=" + this.Takeoff + ", AutoLand=" + this.AutoLand + ", LandFinish=" + this.LandFinish + ", GpsNum=" + this.GpsNum + ", GpsFine=" + this.GpsFine + ", GpsQuality=" + this.GpsQuality + ", mode_gps=" + this.mode_gps + ", RcFastMode=" + this.RcFastMode + ", PTZadj=" + this.PTZadj + ", RFFollow=" + this.RFFollow + ", UserModel=" + this.UserModel + ", GaleWarn=" + this.GaleWarn + ", temperature=" + this.temperature + ", nav_initializing=" + this.nav_initializing + ", time_to_go=" + this.time_to_go + ", imuCalib=" + this.imuCalib + ", magError=" + this.magError + ", magstatus=" + this.magstatus + ", RFval=" + this.RFval + ", specialfly=" + this.specialfly + ", maggus=" + this.maggus + ", Yawstick=" + this.Yawstick + ", cameraset=" + this.cameraset + '}';
    }
}
