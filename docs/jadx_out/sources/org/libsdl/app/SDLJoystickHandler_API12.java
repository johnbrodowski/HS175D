package org.libsdl.app;

import android.view.InputDevice;
import android.view.MotionEvent;
import androidx.core.view.InputDeviceCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class SDLJoystickHandler_API12 extends SDLJoystickHandler {
    private ArrayList<SDLJoystick> mJoysticks = new ArrayList<>();

    static class RangeComparator implements Comparator<InputDevice.MotionRange> {
        RangeComparator() {
        }

        @Override // java.util.Comparator
        public int compare(InputDevice.MotionRange motionRange, InputDevice.MotionRange motionRange2) {
            return motionRange.getAxis() - motionRange2.getAxis();
        }
    }

    static class SDLJoystick {
        public ArrayList<InputDevice.MotionRange> axes;
        public int device_id;
        public ArrayList<InputDevice.MotionRange> hats;
        public String name;

        SDLJoystick() {
        }
    }

    protected SDLJoystick getJoystick(int i7) {
        for (int i8 = 0; i8 < this.mJoysticks.size(); i8++) {
            if (this.mJoysticks.get(i8).device_id == i7) {
                return this.mJoysticks.get(i8);
            }
        }
        return null;
    }

    @Override // org.libsdl.app.SDLJoystickHandler
    public boolean handleMotionEvent(MotionEvent motionEvent) {
        SDLJoystick joystick;
        if ((motionEvent.getSource() & InputDeviceCompat.SOURCE_JOYSTICK) == 0) {
            return true;
        }
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getActionMasked() != 2 || (joystick = getJoystick(motionEvent.getDeviceId())) == null) {
            return true;
        }
        for (int i7 = 0; i7 < joystick.axes.size(); i7++) {
            InputDevice.MotionRange motionRange = joystick.axes.get(i7);
            SDLActivity.onNativeJoy(joystick.device_id, i7, (((motionEvent.getAxisValue(motionRange.getAxis(), actionIndex) - motionRange.getMin()) / motionRange.getRange()) * 2.0f) - 1.0f);
        }
        for (int i8 = 0; i8 < joystick.hats.size(); i8 += 2) {
            SDLActivity.onNativeHat(joystick.device_id, i8 / 2, Math.round(motionEvent.getAxisValue(joystick.hats.get(i8).getAxis(), actionIndex)), Math.round(motionEvent.getAxisValue(joystick.hats.get(i8 + 1).getAxis(), actionIndex)));
        }
        return true;
    }

    @Override // org.libsdl.app.SDLJoystickHandler
    public void pollInputDevices() {
        int[] deviceIds = InputDevice.getDeviceIds();
        int length = deviceIds.length;
        while (true) {
            length--;
            if (length <= -1) {
                break;
            }
            if (getJoystick(deviceIds[length]) == null) {
                SDLJoystick sDLJoystick = new SDLJoystick();
                InputDevice device = InputDevice.getDevice(deviceIds[length]);
                if (SDLActivity.isDeviceSDLJoystick(deviceIds[length])) {
                    sDLJoystick.device_id = deviceIds[length];
                    sDLJoystick.name = device.getName();
                    sDLJoystick.axes = new ArrayList<>();
                    sDLJoystick.hats = new ArrayList<>();
                    List<InputDevice.MotionRange> motionRanges = device.getMotionRanges();
                    Collections.sort(motionRanges, new RangeComparator());
                    for (InputDevice.MotionRange motionRange : motionRanges) {
                        if ((motionRange.getSource() & 16) != 0) {
                            if (motionRange.getAxis() == 15 || motionRange.getAxis() == 16) {
                                sDLJoystick.hats.add(motionRange);
                            } else {
                                sDLJoystick.axes.add(motionRange);
                            }
                        }
                    }
                    this.mJoysticks.add(sDLJoystick);
                    SDLActivity.nativeAddJoystick(sDLJoystick.device_id, sDLJoystick.name, 0, -1, sDLJoystick.axes.size(), sDLJoystick.hats.size() / 2, 0);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < this.mJoysticks.size(); i7++) {
            int i8 = this.mJoysticks.get(i7).device_id;
            int i9 = 0;
            while (i9 < deviceIds.length && i8 != deviceIds[i9]) {
                i9++;
            }
            if (i9 == deviceIds.length) {
                arrayList.add(Integer.valueOf(i8));
            }
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            int iIntValue = ((Integer) arrayList.get(i10)).intValue();
            SDLActivity.nativeRemoveJoystick(iIntValue);
            int i11 = 0;
            while (true) {
                if (i11 >= this.mJoysticks.size()) {
                    break;
                }
                if (this.mJoysticks.get(i11).device_id == iIntValue) {
                    this.mJoysticks.remove(i11);
                    break;
                }
                i11++;
            }
        }
    }
}
