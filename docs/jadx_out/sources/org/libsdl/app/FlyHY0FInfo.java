package org.libsdl.app;

/* JADX INFO: loaded from: classes.dex */
public class FlyHY0FInfo {
    int abort_lowbat_rtl_flag;
    int ack_request;
    int cruise_heading;
    int cruise_hor;
    int cruise_speed_change;
    int cruise_ver;
    int home_gps_lat;
    int home_gps_lon;
    int home_reset_flag;
    int home_type;
    int[] tbd;
    private int length = 49;
    private byte[] data = new byte[49];

    public int getAbort_lowbat_rtl_flag() {
        return this.abort_lowbat_rtl_flag;
    }

    public int getAck_request() {
        return this.ack_request;
    }

    public int getCruise_heading() {
        return this.cruise_heading;
    }

    public int getCruise_hor() {
        return this.cruise_hor;
    }

    public int getCruise_speed_change() {
        return this.cruise_speed_change;
    }

    public int getCruise_ver() {
        return this.cruise_ver;
    }

    public byte[] getData() {
        byte[] bArr = this.data;
        bArr[0] = 104;
        bArr[1] = 15;
        bArr[2] = 45;
        bArr[3] = (byte) this.home_reset_flag;
        bArr[4] = (byte) this.home_type;
        int i7 = this.home_gps_lon;
        bArr[5] = (byte) (i7 & 255);
        bArr[6] = (byte) ((i7 >> 8) & 255);
        bArr[7] = (byte) ((i7 >> 16) & 255);
        bArr[8] = (byte) ((i7 >> 24) & 255);
        int i8 = this.home_gps_lat;
        bArr[9] = (byte) (i8 & 255);
        bArr[10] = (byte) ((i8 >> 8) & 255);
        bArr[11] = (byte) ((i8 >> 16) & 255);
        bArr[12] = (byte) ((i8 >> 24) & 255);
        bArr[20] = (byte) this.abort_lowbat_rtl_flag;
        bArr[48] = 15;
        for (int i9 = 2; i9 < this.length - 1; i9++) {
            byte[] bArr2 = this.data;
            bArr2[48] = (byte) (bArr2[48] ^ bArr2[i9]);
        }
        return this.data;
    }

    public int getHome_gps_lat() {
        return this.home_gps_lat;
    }

    public int getHome_gps_lon() {
        return this.home_gps_lon;
    }

    public int getHome_reset_flag() {
        return this.home_reset_flag;
    }

    public int getHome_type() {
        return this.home_type;
    }

    public void setAbort_lowbat_rtl_flag(int i7) {
        this.abort_lowbat_rtl_flag = i7;
    }

    public void setAck_request(int i7) {
        this.ack_request = i7;
    }

    public void setCruise_heading(int i7) {
        this.cruise_heading = i7;
    }

    public void setCruise_hor(int i7) {
        this.cruise_hor = i7;
    }

    public void setCruise_speed_change(int i7) {
        this.cruise_speed_change = i7;
    }

    public void setCruise_ver(int i7) {
        this.cruise_ver = i7;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setHome_gps_lat(int i7) {
        this.home_gps_lat = i7;
    }

    public void setHome_gps_lon(int i7) {
        this.home_gps_lon = i7;
    }

    public void setHome_reset_flag(int i7) {
        this.home_reset_flag = i7;
    }

    public void setHome_type(int i7) {
        this.home_type = i7;
    }
}
