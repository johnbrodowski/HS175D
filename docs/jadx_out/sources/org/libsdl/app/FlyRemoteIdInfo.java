package org.libsdl.app;

/* JADX INFO: loaded from: classes.dex */
public class FlyRemoteIdInfo {
    int AltitudeBaroDM;
    int AltitudeCoeff;
    int AltitudeGeoDM;
    int AltitudeRefDM;
    int Direction;
    int DistanceM;
    int Latitude;
    int Longitude;
    int OperationalStatus;
    int RIDSta;
    int RIDStatus;
    int RIDUpgradeMode;
    int SpeedHorizontal;
    int SpeedVertical;
    int Timestamp;
    String uasID = "";
    String oprID = "";
    String RIDModel = "";
    String RIDVersion = "";
    String RIDMAC = "";

    public int getAltitudeBaroDM() {
        return this.AltitudeBaroDM;
    }

    public int getAltitudeCoeff() {
        return this.AltitudeCoeff;
    }

    public int getAltitudeGeoDM() {
        return this.AltitudeGeoDM;
    }

    public int getAltitudeRefDM() {
        return this.AltitudeRefDM;
    }

    public int getDirection() {
        return this.Direction;
    }

    public int getDistanceM() {
        return this.DistanceM;
    }

    public int getLatitude() {
        return this.Latitude;
    }

    public int getLongitude() {
        return this.Longitude;
    }

    public int getOperationalStatus() {
        return this.OperationalStatus;
    }

    public String getOprID() {
        return this.oprID;
    }

    public String getRIDMAC() {
        return this.RIDMAC;
    }

    public String getRIDModel() {
        return this.RIDModel;
    }

    public int getRIDSta() {
        return this.RIDSta;
    }

    public int getRIDStatus() {
        return this.RIDStatus;
    }

    public int getRIDUpgradeMode() {
        return this.RIDUpgradeMode;
    }

    public String getRIDVersion() {
        return this.RIDVersion;
    }

    public int getSpeedHorizontal() {
        return this.SpeedHorizontal;
    }

    public int getSpeedVertical() {
        return this.SpeedVertical;
    }

    public int getTimestamp() {
        return this.Timestamp;
    }

    public String getUasID() {
        return this.uasID;
    }

    public void setAltitudeBaroDM(int i7) {
        this.AltitudeBaroDM = i7;
    }

    public void setAltitudeCoeff(int i7) {
        this.AltitudeCoeff = i7;
    }

    public void setAltitudeGeoDM(int i7) {
        this.AltitudeGeoDM = i7;
    }

    public void setAltitudeRefDM(int i7) {
        this.AltitudeRefDM = i7;
    }

    public void setDirection(int i7) {
        this.Direction = i7;
    }

    public void setDistanceM(int i7) {
        this.DistanceM = i7;
    }

    public void setLatitude(int i7) {
        this.Latitude = i7;
    }

    public void setLongitude(int i7) {
        this.Longitude = i7;
    }

    public void setOperationalStatus(int i7) {
        this.OperationalStatus = i7;
    }

    public void setOprID(String str) {
        this.oprID = str;
    }

    public void setRIDMAC(String str) {
        this.RIDMAC = str;
    }

    public void setRIDModel(String str) {
        this.RIDModel = str;
    }

    public void setRIDSta(int i7) {
        this.RIDSta = i7;
    }

    public void setRIDStatus(int i7) {
        this.RIDStatus = i7;
    }

    public void setRIDUpgradeMode(int i7) {
        this.RIDUpgradeMode = i7;
    }

    public void setRIDVersion(String str) {
        this.RIDVersion = str;
    }

    public void setSpeedHorizontal(int i7) {
        this.SpeedHorizontal = i7;
    }

    public void setSpeedVertical(int i7) {
        this.SpeedVertical = i7;
    }

    public void setTimestamp(int i7) {
        this.Timestamp = i7;
    }

    public void setUasID(String str) {
        this.uasID = str;
    }

    public String toString() {
        return "FlyRemoteIdInfo{Timestamp=" + this.Timestamp + ", Latitude=" + this.Latitude + ", Longitude=" + this.Longitude + ", AltitudeBaroDM=" + this.AltitudeBaroDM + ", AltitudeGeoDM=" + this.AltitudeGeoDM + ", AltitudeRefDM=" + this.AltitudeRefDM + ", DistanceM=" + this.DistanceM + ", SpeedHorizontal=" + this.SpeedHorizontal + ", SpeedVertical=" + this.SpeedVertical + ", Direction=" + this.Direction + ", OperationalStatus=" + this.OperationalStatus + ", RIDStatus=" + this.RIDStatus + ", AltitudeCoeff=" + this.AltitudeCoeff + ", RIDUpgradeMode=" + this.RIDUpgradeMode + ", uasID='" + this.uasID + "', oprID='" + this.oprID + "', RIDModel='" + this.RIDModel + "', RIDVersion='" + this.RIDVersion + "', RIDMAC='" + this.RIDMAC + "', RIDSta=" + this.RIDSta + '}';
    }
}
