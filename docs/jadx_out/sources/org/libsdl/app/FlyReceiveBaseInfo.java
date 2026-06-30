package org.libsdl.app;

/* JADX INFO: loaded from: classes.dex */
public class FlyReceiveBaseInfo {
    int Gohomehigh;
    int Maxdistance;
    int Maxhigh;
    int Maxpoint;
    int enable_home_position_modify;
    int enable_special_fly_dis_setting;
    int home_type;
    int takeoff_lat;
    int takeoff_lon;
    String name = "";
    String UavVersion = "";
    String version = "";

    public int getEnable_home_position_modify() {
        return this.enable_home_position_modify;
    }

    public int getGohomehigh() {
        return this.Gohomehigh;
    }

    public int getHome_type() {
        return this.home_type;
    }

    public int getMaxdistance() {
        return this.Maxdistance;
    }

    public int getMaxhigh() {
        return this.Maxhigh;
    }

    public int getMaxpoint() {
        return this.Maxpoint;
    }

    public String getName() {
        return this.name;
    }

    public int getTakeoff_lat() {
        return this.takeoff_lat;
    }

    public int getTakeoff_lon() {
        return this.takeoff_lon;
    }

    public String getUavVersion() {
        return this.UavVersion;
    }

    public String getVersion() {
        return this.version;
    }

    public void setEnable_home_position_modify(int i7) {
        this.enable_home_position_modify = i7;
    }

    public void setGohomehigh(int i7) {
        this.Gohomehigh = i7;
    }

    public void setHome_type(int i7) {
        this.home_type = i7;
    }

    public void setMaxdistance(int i7) {
        this.Maxdistance = i7;
    }

    public void setMaxhigh(int i7) {
        this.Maxhigh = i7;
    }

    public void setMaxpoint(int i7) {
        this.Maxpoint = i7;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTakeoff_lat(int i7) {
        this.takeoff_lat = i7;
    }

    public void setTakeoff_lon(int i7) {
        this.takeoff_lon = i7;
    }

    public void setUavVersion(String str) {
        this.UavVersion = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "FlyReceiveBaseInfo{name='" + this.name + "', Maxhigh=" + this.Maxhigh + ", Maxdistance=" + this.Maxdistance + ", Maxpoint=" + this.Maxpoint + ", version='" + this.version + "', Gohomehigh=" + this.Gohomehigh + '}';
    }
}
