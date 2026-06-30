package org.libsdl.app;

/* JADX INFO: loaded from: classes.dex */
public class FlyHYReceiveInfo {
    int AirplaneHomeLat;
    int AirplaneHomeLon;
    int AirplaneLat;
    int AirplaneLon;
    int Armed;
    int AttitudePitch;
    int AttitudeRoll;
    int AttitudeYaw;
    int AutoLand;
    int BatPer;
    int Bat_extremely_low;
    int CalibProgress;
    int Camera;
    float Distance;
    int DistanceLimit;
    int FarFlySta;
    int FlyMode;
    int GoHomeStatus;
    int GpsFine;
    int HeightLimit;
    int IndoorMode;
    int LandFinish;
    int Low_bat_land;
    int Low_bat_rtl;
    int MagInterfere;
    int MagNeedCal;
    int OADis;
    int OASensor;
    int OAWarn;
    int Photo;
    int RcFastMode;
    int RemoteBatPer;
    int RemoteBatVal;
    int RtlStep;
    int SkyFlySta;
    int Speed;
    int SpiraFlySta;
    int Takeoff;
    int Temperature;
    int TryArm;
    int Velocity;
    int VideoOn;
    int WindAlarm;
    int ZoomInOut;
    int cruise_fly;
    public byte[] data;
    int home_diff;
    int home_reset;
    int imuCalib;
    int need_120_confirm;
    int power_overload;
    int sp_heading;
    int time_to_go;
    int wind_speed;
    public String hexString = "";
    int Altitude = 1000;
    int BatVal = 0;
    int GpsNum = 0;
    int GpsQuality = 0;
    int Mode_gps = -1;
    int LowBat = -1;
    int InsInitOk = 1;
    int BaroInitOk = 1;
    int MagInitOk = 1;
    int GpsInitOk = 1;
    int FlowInitOk = 1;
    int TofInitOk = 1;
    int InsCalib = 1;
    int MagXYCalib = 1;
    int MagZCalib = 1;
    int nav_initializing = 1;

    public int getAirplaneHomeLat() {
        return this.AirplaneHomeLat;
    }

    public int getAirplaneHomeLon() {
        return this.AirplaneHomeLon;
    }

    public int getAirplaneLat() {
        return this.AirplaneLat;
    }

    public int getAirplaneLon() {
        return this.AirplaneLon;
    }

    public int getAltitude() {
        return this.Altitude;
    }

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

    public int getBatPer() {
        return this.BatPer;
    }

    public int getBatVal() {
        return this.BatVal;
    }

    public int getBat_extremely_low() {
        return this.Bat_extremely_low;
    }

    public int getCalibProgress() {
        return this.CalibProgress;
    }

    public int getCamera() {
        return this.Camera;
    }

    public int getCruise_fly() {
        return this.cruise_fly;
    }

    public byte[] getData() {
        return this.data;
    }

    public float getDistance() {
        return this.Distance;
    }

    public int getDistanceLimit() {
        return this.DistanceLimit;
    }

    public int getFarFlySta() {
        return this.FarFlySta;
    }

    public int getFlowInitOk() {
        return this.FlowInitOk;
    }

    public int getFlyMode() {
        return this.FlyMode;
    }

    public FlyReceiveGPSInfo getFlyReceiveGPSInfo(FlyReceiveGPSInfo flyReceiveGPSInfo) {
        flyReceiveGPSInfo.setAirplaneLon(getAirplaneLon());
        flyReceiveGPSInfo.setAirplaneLat(getAirplaneLat());
        flyReceiveGPSInfo.setAltitude(getAltitude());
        flyReceiveGPSInfo.setDistance((int) getDistance());
        flyReceiveGPSInfo.setSpeed(getSpeed());
        flyReceiveGPSInfo.setVelocity(getVelocity());
        flyReceiveGPSInfo.setAirplaneHomeLon(getAirplaneHomeLon());
        flyReceiveGPSInfo.setAirplaneHomeLat(getAirplaneHomeLat());
        return flyReceiveGPSInfo;
    }

    public FlyReceiveInfo getFlyReceiveInfo(FlyReceiveInfo flyReceiveInfo) {
        flyReceiveInfo.setAttitudeRoll(getAttitudeRoll());
        flyReceiveInfo.setAttitudePitch(getAttitudePitch());
        flyReceiveInfo.setAttitudeYaw(getAttitudeYaw());
        flyReceiveInfo.setInsInitOk(getInsInitOk());
        flyReceiveInfo.setBaroInitOk(getBaroInitOk());
        flyReceiveInfo.setMagInitOk(getMagInitOk());
        flyReceiveInfo.setGpsInitOk(getGpsInitOk());
        flyReceiveInfo.setFlowInitOk(getFlowInitOk());
        flyReceiveInfo.setTime_to_go(getTime_to_go());
        if (getMagXYCalib() == 0) {
            flyReceiveInfo.setMagstatus(1);
        } else if (getMagZCalib() == 0) {
            flyReceiveInfo.setMagstatus(2);
        } else if (flyReceiveInfo.getMagZCalib() == 0) {
            flyReceiveInfo.setMagstatus(3);
        } else {
            flyReceiveInfo.setMagstatus(0);
        }
        flyReceiveInfo.setInsCalib(getInsCalib());
        flyReceiveInfo.setMagXYCalib(getMagXYCalib());
        flyReceiveInfo.setMagZCalib(getMagZCalib());
        flyReceiveInfo.setCalibProgress(getCalibProgress());
        flyReceiveInfo.setBatVal(getBatVal() / 10);
        flyReceiveInfo.setLowBat(getLowBat());
        flyReceiveInfo.setArmed(getArmed());
        flyReceiveInfo.setFlyMode(getFlyMode());
        flyReceiveInfo.setGoHomeStatu(getGoHomeStatus());
        flyReceiveInfo.setPhoto(getPhoto());
        flyReceiveInfo.setCamera(getCamera());
        flyReceiveInfo.setVideoOn(getVideoOn());
        flyReceiveInfo.setTakeoff(getTakeoff());
        flyReceiveInfo.setAutoLand(getAutoLand());
        flyReceiveInfo.setLandFinish(getLandFinish());
        flyReceiveInfo.setGpsNum(getGpsNum());
        flyReceiveInfo.setGpsFine(getGpsFine());
        flyReceiveInfo.setGpsQuality(getGpsQuality());
        flyReceiveInfo.setMode_gps(getMode_gps());
        flyReceiveInfo.setRcFastMode(getRcFastMode());
        flyReceiveInfo.setPower_overload(getPower_overload());
        return flyReceiveInfo;
    }

    public FlyReceiveInfo2 getFlyReceiveInfo2(FlyReceiveInfo2 flyReceiveInfo2) {
        flyReceiveInfo2.setMagInterference(getMagInterfere());
        flyReceiveInfo2.setBatVal(getBatVal());
        flyReceiveInfo2.setGpsQuality(getGpsQuality());
        flyReceiveInfo2.setBatPer(getBatPer());
        flyReceiveInfo2.setRmoteVol(getRemoteBatPer());
        flyReceiveInfo2.setHeighLimt(getHeightLimit());
        flyReceiveInfo2.setDistanceLimit(getDistanceLimit());
        flyReceiveInfo2.setOAWarn(getOAWarn());
        flyReceiveInfo2.setOADis(getOADis());
        flyReceiveInfo2.setMagNeedCal(getMagNeedCal());
        flyReceiveInfo2.setOASensor(getOASensor());
        flyReceiveInfo2.setZoomInOut(getZoomInOut());
        flyReceiveInfo2.setRtlStep(getRtlStep());
        flyReceiveInfo2.setSkyFlySta(getSkyFlySta());
        flyReceiveInfo2.setFarFlySta(getFarFlySta());
        flyReceiveInfo2.setSpiralSta(getSpiraFlySta());
        flyReceiveInfo2.setLow_bat_rtl(getLow_bat_rtl());
        flyReceiveInfo2.setLow_bat_land(getLow_bat_land());
        flyReceiveInfo2.setBat_extremely_low(getBat_extremely_low());
        return flyReceiveInfo2;
    }

    public int getGoHomeStatus() {
        return this.GoHomeStatus;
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

    public int getHeightLimit() {
        return this.HeightLimit;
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

    public int getLow_bat_land() {
        return this.Low_bat_land;
    }

    public int getLow_bat_rtl() {
        return this.Low_bat_rtl;
    }

    public int getMagInitOk() {
        return this.MagInitOk;
    }

    public int getMagInterfere() {
        return this.MagInterfere;
    }

    public int getMagNeedCal() {
        return this.MagNeedCal;
    }

    public int getMagXYCalib() {
        return this.MagXYCalib;
    }

    public int getMagZCalib() {
        return this.MagZCalib;
    }

    public int getMode_gps() {
        return this.Mode_gps;
    }

    public int getNav_initializing() {
        return this.nav_initializing;
    }

    public int getNeed_120_confirm() {
        return this.need_120_confirm;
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

    public int getPhoto() {
        return this.Photo;
    }

    public int getPower_overload() {
        return this.power_overload;
    }

    public int getRcFastMode() {
        return this.RcFastMode;
    }

    public int getRemoteBatPer() {
        return this.RemoteBatPer;
    }

    public int getRemoteBatVal() {
        return this.RemoteBatVal;
    }

    public int getRtlStep() {
        return this.RtlStep;
    }

    public int getSkyFlySta() {
        return this.SkyFlySta;
    }

    public int getSp_heading() {
        return this.sp_heading;
    }

    public int getSpeed() {
        return this.Speed;
    }

    public int getSpiraFlySta() {
        return this.SpiraFlySta;
    }

    public int getTakeoff() {
        return this.Takeoff;
    }

    public int getTemperature() {
        return this.Temperature;
    }

    public int getTime_to_go() {
        return this.time_to_go;
    }

    public int getTofInitOk() {
        return this.TofInitOk;
    }

    public int getTryArm() {
        return this.TryArm;
    }

    public int getVelocity() {
        return this.Velocity;
    }

    public int getVideoOn() {
        return this.VideoOn;
    }

    public int getWindAlarm() {
        return this.WindAlarm;
    }

    public int getWind_speed() {
        return this.wind_speed;
    }

    public int getZoomInOut() {
        return this.ZoomInOut;
    }

    public void setAirplaneHomeLat(int i7) {
        this.AirplaneHomeLat = i7;
    }

    public void setAirplaneHomeLon(int i7) {
        this.AirplaneHomeLon = i7;
    }

    public void setAirplaneLat(int i7) {
        this.AirplaneLat = i7;
    }

    public void setAirplaneLon(int i7) {
        this.AirplaneLon = i7;
    }

    public void setAltitude(int i7) {
        this.Altitude = i7;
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

    public void setBatPer(int i7) {
        this.BatPer = i7;
    }

    public void setBatVal(int i7) {
        this.BatVal = i7;
    }

    public void setBat_extremely_low(int i7) {
        this.Bat_extremely_low = i7;
    }

    public void setCalibProgress(int i7) {
        this.CalibProgress = i7;
    }

    public void setCamera(int i7) {
        this.Camera = i7;
    }

    public void setCruise_fly(int i7) {
        this.cruise_fly = i7;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setDistance(float f7) {
        this.Distance = f7;
    }

    public void setDistanceLimit(int i7) {
        this.DistanceLimit = i7;
    }

    public void setFarFlySta(int i7) {
        this.FarFlySta = i7;
    }

    public void setFlowInitOk(int i7) {
        this.FlowInitOk = i7;
    }

    public void setFlyMode(int i7) {
        this.FlyMode = i7;
    }

    public void setGoHomeStatus(int i7) {
        this.GoHomeStatus = i7;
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

    public void setHeightLimit(int i7) {
        this.HeightLimit = i7;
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

    public void setLow_bat_land(int i7) {
        this.Low_bat_land = i7;
    }

    public void setLow_bat_rtl(int i7) {
        this.Low_bat_rtl = i7;
    }

    public void setMagInitOk(int i7) {
        this.MagInitOk = i7;
    }

    public void setMagInterfere(int i7) {
        this.MagInterfere = i7;
    }

    public void setMagNeedCal(int i7) {
        this.MagNeedCal = i7;
    }

    public void setMagXYCalib(int i7) {
        this.MagXYCalib = i7;
    }

    public void setMagZCalib(int i7) {
        this.MagZCalib = i7;
    }

    public void setMode_gps(int i7) {
        this.Mode_gps = i7;
    }

    public void setNav_initializing(int i7) {
        this.nav_initializing = i7;
    }

    public void setNeed_120_confirm(int i7) {
        this.need_120_confirm = i7;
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

    public void setPhoto(int i7) {
        this.Photo = i7;
    }

    public void setPower_overload(int i7) {
        this.power_overload = i7;
    }

    public void setRcFastMode(int i7) {
        this.RcFastMode = i7;
    }

    public void setRemoteBatPer(int i7) {
        this.RemoteBatPer = i7;
    }

    public void setRemoteBatVal(int i7) {
        this.RemoteBatVal = i7;
    }

    public void setRtlStep(int i7) {
        this.RtlStep = i7;
    }

    public void setSkyFlySta(int i7) {
        this.SkyFlySta = i7;
    }

    public void setSp_heading(int i7) {
        this.sp_heading = i7;
    }

    public void setSpeed(int i7) {
        this.Speed = i7;
    }

    public void setSpiraFlySta(int i7) {
        this.SpiraFlySta = i7;
    }

    public void setTakeoff(int i7) {
        this.Takeoff = i7;
    }

    public void setTemperature(int i7) {
        this.Temperature = i7;
    }

    public void setTime_to_go(int i7) {
        this.time_to_go = i7;
    }

    public void setTofInitOk(int i7) {
        this.TofInitOk = i7;
    }

    public void setTryArm(int i7) {
        this.TryArm = i7;
    }

    public void setVelocity(int i7) {
        this.Velocity = i7;
    }

    public void setVideoOn(int i7) {
        this.VideoOn = i7;
    }

    public void setWindAlarm(int i7) {
        this.WindAlarm = i7;
    }

    public void setWind_speed(int i7) {
        this.wind_speed = i7;
    }

    public void setZoomInOut(int i7) {
        this.ZoomInOut = i7;
    }

    public String toString() {
        return "FlyHYReceiveInfo{AttitudeRoll=" + this.AttitudeRoll + ", AttitudePitch=" + this.AttitudePitch + ", AttitudeYaw=" + this.AttitudeYaw + ", Altitude=" + this.Altitude + ", Distance=" + this.Distance + ", Speed=" + this.Speed + ", Velocity=" + this.Velocity + ", wind_speed=" + this.wind_speed + ", AirplaneLon=" + this.AirplaneLon + ", AirplaneLat=" + this.AirplaneLat + ", AirplaneHomeLon=" + this.AirplaneHomeLon + ", AirplaneHomeLat=" + this.AirplaneHomeLat + ", MagInterfere=" + this.MagInterfere + ", BatVal=" + this.BatVal + ", BatPer=" + this.BatPer + ", RemoteBatVal=" + this.RemoteBatVal + ", RemoteBatPer=" + this.RemoteBatPer + ", GpsNum=" + this.GpsNum + ", GpsFine=" + this.GpsFine + ", GpsQuality=" + this.GpsQuality + ", Mode_gps=" + this.Mode_gps + ", RcFastMode=" + this.RcFastMode + ", Temperature=" + this.Temperature + ", time_to_go=" + this.time_to_go + ", imuCalib=" + this.imuCalib + ", CalibProgress=" + this.CalibProgress + ", LowBat=" + this.LowBat + ", Armed=" + this.Armed + ", FlyMode=" + this.FlyMode + ", GoHomeStatus=" + this.GoHomeStatus + ", OADis=" + this.OADis + ", ZoomInOut=" + this.ZoomInOut + ", RtlStep=" + this.RtlStep + ", SkyFlySta=" + this.SkyFlySta + ", FarFlySta=" + this.FarFlySta + ", SpiraFlySta=" + this.SpiraFlySta + ", TryArm=" + this.TryArm + ", InsInitOk=" + this.InsInitOk + ", BaroInitOk=" + this.BaroInitOk + ", MagInitOk=" + this.MagInitOk + ", GpsInitOk=" + this.GpsInitOk + ", FlowInitOk=" + this.FlowInitOk + ", TofInitOk=" + this.TofInitOk + ", InsCalib=" + this.InsCalib + ", MagXYCalib=" + this.MagXYCalib + ", MagZCalib=" + this.MagZCalib + ", MagNeedCal=" + this.MagNeedCal + ", Photo=" + this.Photo + ", Camera=" + this.Camera + ", VideoOn=" + this.VideoOn + ", Takeoff=" + this.Takeoff + ", AutoLand=" + this.AutoLand + ", LandFinish=" + this.LandFinish + ", WindAlarm=" + this.WindAlarm + ", nav_initializing=" + this.nav_initializing + ", IndoorMode=" + this.IndoorMode + ", HeightLimit=" + this.HeightLimit + ", DistanceLimit=" + this.DistanceLimit + ", OAWarn=" + this.OAWarn + ", OASensor=" + this.OASensor + ", Low_bat_rtl=" + this.Low_bat_rtl + ", Low_bat_land=" + this.Low_bat_land + ", Bat_extremely_low=" + this.Bat_extremely_low + ", home_reset=" + this.home_reset + '}';
    }
}
