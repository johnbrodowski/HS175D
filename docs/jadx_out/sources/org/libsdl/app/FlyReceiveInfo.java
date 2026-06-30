package org.libsdl.app;

/* JADX INFO: loaded from: classes.dex */
public class FlyReceiveInfo {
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
    int InsInitOk;
    int LandFinish;
    int MagInitOk;
    int PTZadj;
    int Photo;
    int RFval;
    int Takeoff;
    int TempOver;
    int VideoOn;
    int cameraset;
    int cruise_fly;
    int firstlock;
    int home_diff;
    int home_reset;
    int imuCalib;
    int magError;
    int maggus;
    int need_120_confirm;
    int pitch;
    int power_overload;
    int propeller_fail;
    int roll;
    int sp_heading;
    int specialfly;
    int temperature;
    int thro;
    int time_to_go;
    int yaw;
    public String hexString = "";
    int InsCalib = 1;
    int MagXYCalib = 1;
    int MagZCalib = 1;
    int BatVal = -1;
    int LowBat = -1;
    int GpsNum = -1;
    int GpsQuality = -1;
    int mode_gps = -1;
    int RcFastMode = 3;
    int magstatus = 3;
    int nav_initializing = 1;
    int TofInitOk = 1;
    int IndoorMode = -1;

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

    public int getCruise_fly() {
        return this.cruise_fly;
    }

    public int getCurrOver() {
        return this.CurrOver;
    }

    public int getFirstlock() {
        return this.firstlock;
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
        return this.hexString;
    }

    public int getHome_diff() {
        return this.home_diff;
    }

    public int getHome_reset() {
        return this.home_reset;
    }

    public int getImuCalib() {
        return this.imuCalib;
    }

    public int getIndoorMode() {
        return this.IndoorMode;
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

    public int getNeed_120_confirm() {
        return this.need_120_confirm;
    }

    public int getPTZadj() {
        return this.PTZadj;
    }

    public int getPhoto() {
        return this.Photo;
    }

    public int getPitch() {
        return this.pitch;
    }

    public int getPower_overload() {
        return this.power_overload;
    }

    public int getPropeller_fail() {
        return this.propeller_fail;
    }

    public int getRFval() {
        return this.RFval;
    }

    public int getRcFastMode() {
        return this.RcFastMode;
    }

    public int getRoll() {
        return this.roll;
    }

    public int getSp_heading() {
        return this.sp_heading;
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

    public int getThro() {
        return this.thro;
    }

    public int getTime_to_go() {
        return this.time_to_go;
    }

    public int getTofInitOk() {
        return this.TofInitOk;
    }

    public int getVideoOn() {
        return this.VideoOn;
    }

    public int getYaw() {
        return this.yaw;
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

    public void setCruise_fly(int i7) {
        this.cruise_fly = i7;
    }

    public void setCurrOver(int i7) {
        this.CurrOver = i7;
    }

    public void setFirstlock(int i7) {
        this.firstlock = i7;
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

    public void setHome_diff(int i7) {
        this.home_diff = i7;
    }

    public void setHome_reset(int i7) {
        this.home_reset = i7;
    }

    public void setImuCalib(int i7) {
        this.imuCalib = i7;
    }

    public void setIndoorMode(int i7) {
        this.IndoorMode = i7;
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

    public void setNeed_120_confirm(int i7) {
        this.need_120_confirm = i7;
    }

    public void setPTZadj(int i7) {
        this.PTZadj = i7;
    }

    public void setPhoto(int i7) {
        this.Photo = i7;
    }

    public void setPitch(int i7) {
        this.pitch = i7;
    }

    public void setPower_overload(int i7) {
        this.power_overload = i7;
    }

    public void setPropeller_fail(int i7) {
        this.propeller_fail = i7;
    }

    public void setRFval(int i7) {
        this.RFval = i7;
    }

    public void setRcFastMode(int i7) {
        this.RcFastMode = i7;
    }

    public void setRoll(int i7) {
        this.roll = i7;
    }

    public void setSp_heading(int i7) {
        this.sp_heading = i7;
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

    public void setThro(int i7) {
        this.thro = i7;
    }

    public void setTime_to_go(int i7) {
        this.time_to_go = i7;
    }

    public void setTofInitOk(int i7) {
        this.TofInitOk = i7;
    }

    public void setVideoOn(int i7) {
        this.VideoOn = i7;
    }

    public void setYaw(int i7) {
        this.yaw = i7;
    }

    public String toString() {
        return "FlyReceiveInfo{hexString='" + this.hexString + "', AttitudeRoll=" + this.AttitudeRoll + ", AttitudePitch=" + this.AttitudePitch + ", AttitudeYaw=" + this.AttitudeYaw + ", InsInitOk=" + this.InsInitOk + ", BaroInitOk=" + this.BaroInitOk + ", MagInitOk=" + this.MagInitOk + ", GpsInitOk=" + this.GpsInitOk + ", FlowInitOk=" + this.FlowInitOk + ", InsCalib=" + this.InsCalib + ", MagXYCalib=" + this.MagXYCalib + ", MagZCalib=" + this.MagZCalib + "\n, CalibProgress=" + this.CalibProgress + ", BatVal=" + this.BatVal + ", LowBat=" + this.LowBat + ", TempOver=" + this.TempOver + ", CurrOver=" + this.CurrOver + ", Armed=" + this.Armed + ", FlyMode=" + this.FlyMode + ", GoHomeStatu=" + this.GoHomeStatu + ", Photo=" + this.Photo + ", Camera=" + this.Camera + ", VideoOn=" + this.VideoOn + ", Takeoff=" + this.Takeoff + ", AutoLand=" + this.AutoLand + ", LandFinish=" + this.LandFinish + ", GpsNum=" + this.GpsNum + ", GpsFine=" + this.GpsFine + ", GpsQuality=" + this.GpsQuality + ", mode_gps=" + this.mode_gps + ", RcFastMode=" + this.RcFastMode + ", PTZadj=" + this.PTZadj + ", magError=" + this.magError + ", magstatus=" + this.magstatus + ", RFval=" + this.RFval + ", specialfly=" + this.specialfly + ", maggus=" + this.maggus + ", cameraset=" + this.cameraset + ", firstlock=" + this.firstlock + ", roll=" + this.roll + ", pitch=" + this.pitch + ", thro=" + this.thro + ", yaw=" + this.yaw + '}';
    }
}
