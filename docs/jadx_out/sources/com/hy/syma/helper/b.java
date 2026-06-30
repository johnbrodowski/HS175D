package com.hy.syma.helper;

import org.libsdl.app.FlyReceiveHYInfo;
import org.libsdl.app.FlyReceiveInfo;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static void a(FlyReceiveHYInfo flyReceiveHYInfo, FlyReceiveInfo flyReceiveInfo) {
        flyReceiveInfo.setArmed(flyReceiveHYInfo.getArmed());
        flyReceiveInfo.setAttitudeRoll(flyReceiveHYInfo.getAttitudeRoll());
        flyReceiveInfo.setAutoLand(flyReceiveHYInfo.getAutoLand());
        flyReceiveInfo.setAttitudePitch(flyReceiveHYInfo.getAttitudePitch());
        flyReceiveInfo.setAttitudeYaw(flyReceiveHYInfo.getAttitudeYaw());
        flyReceiveInfo.setBaroInitOk(flyReceiveHYInfo.getBaroInitOk());
        flyReceiveInfo.setBatVal(flyReceiveHYInfo.getBatVal());
        flyReceiveInfo.setCamera(flyReceiveHYInfo.getCamera());
        flyReceiveInfo.setCalibProgress(flyReceiveHYInfo.getCalibProgress());
        flyReceiveInfo.setCurrOver(flyReceiveHYInfo.getCurrOver());
        flyReceiveInfo.setFlyMode(flyReceiveHYInfo.getFlyMode());
        flyReceiveInfo.setFlowInitOk(flyReceiveHYInfo.getFlowInitOk());
        flyReceiveInfo.setGpsFine(flyReceiveHYInfo.getGpsFine());
        flyReceiveInfo.setGoHomeStatu(flyReceiveHYInfo.getGoHomeStatu());
        flyReceiveInfo.setGpsInitOk(flyReceiveHYInfo.getGpsInitOk());
        flyReceiveInfo.setGpsNum(flyReceiveHYInfo.getGpsNum());
        flyReceiveInfo.setGpsQuality(flyReceiveHYInfo.getGpsQuality());
        flyReceiveInfo.setHexString(flyReceiveHYInfo.getHexString());
        flyReceiveInfo.setInsCalib(flyReceiveHYInfo.getInsCalib());
        flyReceiveInfo.setInsInitOk(flyReceiveHYInfo.getInsInitOk());
        flyReceiveInfo.setMaggus(flyReceiveHYInfo.getMaggus());
        flyReceiveInfo.setMagError(flyReceiveHYInfo.getMagError());
        flyReceiveInfo.setLandFinish(flyReceiveHYInfo.getLandFinish());
        flyReceiveInfo.setLowBat(flyReceiveHYInfo.getLowBat());
        flyReceiveInfo.setMagXYCalib(flyReceiveHYInfo.getMagXYCalib());
        flyReceiveInfo.setMagZCalib(flyReceiveHYInfo.getMagZCalib());
        flyReceiveInfo.setMode_gps(flyReceiveHYInfo.getMode_gps());
        flyReceiveInfo.setMagInitOk(flyReceiveHYInfo.getMagInitOk());
        flyReceiveInfo.setMagstatus(flyReceiveHYInfo.getMagstatus());
        flyReceiveInfo.setSpecialfly(flyReceiveHYInfo.getSpecialfly());
        flyReceiveInfo.setPhoto(flyReceiveHYInfo.getPhoto());
        flyReceiveInfo.setPTZadj(flyReceiveHYInfo.getPTZadj());
        flyReceiveInfo.setRcFastMode(flyReceiveHYInfo.getRcFastMode());
        flyReceiveInfo.setRFval(flyReceiveHYInfo.getRFval());
        flyReceiveInfo.setTakeoff(flyReceiveHYInfo.getTakeoff());
        flyReceiveInfo.setTempOver(flyReceiveHYInfo.getTempOver());
        flyReceiveInfo.setVideoOn(flyReceiveHYInfo.getVideoOn());
    }
}
