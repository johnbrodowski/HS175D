package org.libsdl.app;

/* JADX INFO: loaded from: classes.dex */
public class FlyReceiveTmpInfo {
    public static final int FLY_START = 1;
    public static final int FLY_STOP = 0;
    int AirplaneLat;
    int AirplaneLon;
    int AttitudePitch;
    int AttitudeRoll;
    int AttitudeYaw;
    int BaroInitOk;
    int BatVal;
    int FlowInitOk;
    int GpsFine;
    int GpsInitOk;
    int GpsNum;
    int GpsQuality;
    int InsInitOk;
    int MagInitOk;
    int acc_x;
    int acc_y;
    int acc_z;
    int baro_alt;
    int current1;
    int current2;
    int gyro_x;
    int gyro_y;
    int gyro_z;
    public String hexString = "";
    int mag_x;
    int mag_y;
    int mag_z;
    int temperature;

    public int getAcc_x() {
        return this.acc_x;
    }

    public int getAcc_y() {
        return this.acc_y;
    }

    public int getAcc_z() {
        return this.acc_z;
    }

    public int getAirplaneLat() {
        return this.AirplaneLat;
    }

    public int getAirplaneLon() {
        return this.AirplaneLon;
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

    public int getBaroInitOk() {
        return this.BaroInitOk;
    }

    public int getBaro_alt() {
        return this.baro_alt;
    }

    public int getBatVal() {
        return this.BatVal;
    }

    public int getCurrent1() {
        return this.current1;
    }

    public int getCurrent2() {
        return this.current2;
    }

    public int getFlowInitOk() {
        return this.FlowInitOk;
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

    public int getGyro_x() {
        return this.gyro_x;
    }

    public int getGyro_y() {
        return this.gyro_y;
    }

    public int getGyro_z() {
        return this.gyro_z;
    }

    public String getHexString() {
        return this.hexString;
    }

    public int getInsInitOk() {
        return this.InsInitOk;
    }

    public int getMagInitOk() {
        return this.MagInitOk;
    }

    public int getMag_x() {
        return this.mag_x;
    }

    public int getMag_y() {
        return this.mag_y;
    }

    public int getMag_z() {
        return this.mag_z;
    }

    public int getTemperature() {
        return this.temperature;
    }

    public void setAcc_x(int i7) {
        this.acc_x = i7;
    }

    public void setAcc_y(int i7) {
        this.acc_y = i7;
    }

    public void setAcc_z(int i7) {
        this.acc_z = i7;
    }

    public void setAirplaneLat(int i7) {
        this.AirplaneLat = i7;
    }

    public void setAirplaneLon(int i7) {
        this.AirplaneLon = i7;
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

    public void setBaroInitOk(int i7) {
        this.BaroInitOk = i7;
    }

    public void setBaro_alt(int i7) {
        this.baro_alt = i7;
    }

    public void setBatVal(int i7) {
        this.BatVal = i7;
    }

    public void setCurrent1(int i7) {
        this.current1 = i7;
    }

    public void setCurrent2(int i7) {
        this.current2 = i7;
    }

    public void setFlowInitOk(int i7) {
        this.FlowInitOk = i7;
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

    public void setGyro_x(int i7) {
        this.gyro_x = i7;
    }

    public void setGyro_y(int i7) {
        this.gyro_y = i7;
    }

    public void setGyro_z(int i7) {
        this.gyro_z = i7;
    }

    public void setHexString(String str) {
        this.hexString = str;
    }

    public void setInsInitOk(int i7) {
        this.InsInitOk = i7;
    }

    public void setMagInitOk(int i7) {
        this.MagInitOk = i7;
    }

    public void setMag_x(int i7) {
        this.mag_x = i7;
    }

    public void setMag_y(int i7) {
        this.mag_y = i7;
    }

    public void setMag_z(int i7) {
        this.mag_z = i7;
    }

    public void setTemperature(int i7) {
        this.temperature = i7;
    }

    public String toString() {
        return "gyro_x:" + this.gyro_x + "; gyro_y:" + this.gyro_y + "; gyro_z:" + this.gyro_z + ";\n acc_x:" + this.acc_x + "; acc_y:" + this.acc_y + "; acc_z:" + this.acc_z + ";\n mag_x:" + this.mag_x + "; mag_y:" + this.mag_y + "; mag_z:" + this.mag_z + ";\n BatVal:" + this.BatVal + "; GpsNum:" + this.GpsNum + "; AttitudeRoll:" + this.AttitudeRoll + "; AttitudePitch:" + this.AttitudePitch + "; AttitudeYaw:" + this.AttitudeYaw + ";\n InsInitOk:" + this.InsInitOk + "; BaroInitOk:" + this.BaroInitOk + "; MagInitOk:" + this.MagInitOk + "; GpsInitOk:" + this.GpsInitOk + "; FlowInitOk:" + this.FlowInitOk + ";\n AirplaneLon:" + this.AirplaneLon + "; AirplaneLat:" + this.AirplaneLat + "; temperature:" + this.temperature + "; baro_alt:" + this.baro_alt + ";\n GpsFine:" + this.GpsFine + "; GpsQuality:" + this.GpsQuality + "; current1:" + this.current1 + "; current2:" + this.current2;
    }
}
