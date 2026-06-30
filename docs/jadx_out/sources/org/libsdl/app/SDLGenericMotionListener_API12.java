package org.libsdl.app;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class SDLGenericMotionListener_API12 implements View.OnGenericMotionListener {
    SDLGenericMotionListener_API12() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r5 != 16777232) goto L15;
     */
    @Override // android.view.View.OnGenericMotionListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onGenericMotion(android.view.View r5, android.view.MotionEvent r6) {
        /*
            r4 = this;
            int r5 = r6.getSource()
            r0 = 513(0x201, float:7.19E-43)
            if (r5 == r0) goto L40
            r0 = 1025(0x401, float:1.436E-42)
            if (r5 == r0) goto L40
            r0 = 8194(0x2002, float:1.1482E-41)
            r1 = 0
            if (r5 == r0) goto L17
            r0 = 16777232(0x1000010, float:2.3509932E-38)
            if (r5 == r0) goto L40
            goto L23
        L17:
            int r5 = r6.getActionMasked()
            r0 = 7
            r2 = 1
            if (r5 == r0) goto L34
            r0 = 8
            if (r5 == r0) goto L24
        L23:
            return r1
        L24:
            r0 = 10
            float r0 = r6.getAxisValue(r0, r1)
            r3 = 9
            float r6 = r6.getAxisValue(r3, r1)
            org.libsdl.app.SDLActivity.onNativeMouse(r1, r5, r0, r6)
            return r2
        L34:
            float r0 = r6.getX(r1)
            float r6 = r6.getY(r1)
            org.libsdl.app.SDLActivity.onNativeMouse(r1, r5, r0, r6)
            return r2
        L40:
            boolean r5 = org.libsdl.app.SDLActivity.handleJoystickMotionEvent(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: org.libsdl.app.SDLGenericMotionListener_API12.onGenericMotion(android.view.View, android.view.MotionEvent):boolean");
    }
}
