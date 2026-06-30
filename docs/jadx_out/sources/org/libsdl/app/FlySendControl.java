package org.libsdl.app;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class FlySendControl {
    private int CloseTx;
    private int CloseTxCnt;
    private int FarFly;
    private int IndoorMode;
    private int SkyFly;
    private int SpiraFly;
    private int SportMode;
    private int dis_setting;
    private int onfirm_120m;
    private int visualOA;
    private int visualOAWarn;
    private int length = 12;
    private byte[] data = new byte[12];

    public int getCloseTx() {
        return this.CloseTx;
    }

    public int getCloseTxCnt() {
        return this.CloseTxCnt;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getDis_setting() {
        return this.dis_setting;
    }

    public int getFarFly() {
        return this.FarFly;
    }

    public int getIndoorMode() {
        return this.IndoorMode;
    }

    public int getLength() {
        return this.length;
    }

    public int getOnfirm_120m() {
        return this.onfirm_120m;
    }

    public int getSkyFly() {
        return this.SkyFly;
    }

    public int getSpiraFly() {
        return this.SpiraFly;
    }

    public int getSportMode() {
        return this.SportMode;
    }

    public int getVisualOA() {
        return this.visualOA;
    }

    public int getVisualOAWarn() {
        return this.visualOAWarn;
    }

    public void setCloseTx(int i7) {
        this.CloseTx = i7;
    }

    public void setCloseTxCnt(int i7) {
        this.CloseTxCnt = i7;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setDis_setting(int i7) {
        this.dis_setting = i7;
    }

    public void setFarFly(int i7) {
        this.FarFly = i7;
    }

    public void setIndoorMode(int i7) {
        this.IndoorMode = i7;
    }

    public void setLength(int i7) {
        this.length = i7;
    }

    public void setOnfirm_120m(int i7) {
        this.onfirm_120m = i7;
    }

    public void setSkyFly(int i7) {
        this.SkyFly = i7;
    }

    public void setSpiraFly(int i7) {
        this.SpiraFly = i7;
    }

    public void setSportMode(int i7) {
        this.SportMode = i7;
    }

    public void setVisualOA(int i7) {
        this.visualOA = i7;
    }

    public void setVisualOAWarn(int i7) {
        this.visualOAWarn = i7;
    }

    public String toString() {
        return "FlySendControl{data=" + Arrays.toString(this.data) + ", length=" + this.length + ", IndoorMode=" + this.IndoorMode + ", CloseTx=" + this.CloseTx + ", CloseTxCnt=" + this.CloseTxCnt + ", SportMode=" + this.SportMode + ", visualOA=" + this.visualOA + ", visualOAWarn=" + this.visualOAWarn + ", SkyFly=" + this.SkyFly + ", FarFly=" + this.FarFly + ", SpiraFly=" + this.SpiraFly + ", onfirm_120m=" + this.onfirm_120m + ", dis_setting=" + this.dis_setting + '}';
    }
}
