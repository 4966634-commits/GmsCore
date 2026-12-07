package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class xf3 {

    public static class a {
        public static final xf3 a = new xf3();
    }

    public static xf3 a() {
        return a.a;
    }

    public void b(xo7 xo7Var) {
        hnp.a("ColorOsApi", "[initListener] --> onConnected success");
        d26 d26Var = lo4.devicePrimary;
        d26Var.fileApi.i("WF://custom", xo7Var);
        d26Var.fileApi.l("WF://custom", xo7Var);
        d26Var.fileApi.i("WF://memory", xo7Var);
        d26Var.fileApi.l("WF://memory", xo7Var);
        d26Var.fileApi.i("WF://memory/start", xo7Var);
        d26Var.fileApi.l("WF://memory/start", xo7Var);
        d26Var.fileApi.i("WF://outfit/addStyle", xo7Var);
        d26Var.fileApi.l("WF://outfit/addStyle", xo7Var);
        d26Var.fileApi.i("WF://wf/add", xo7Var);
        d26Var.fileApi.l("WF://wf/add", xo7Var);
        d26Var.fileApi.i("WF://handPainted", xo7Var);
        d26Var.fileApi.l("WF://handPainted", xo7Var);
        d26Var.fileApi.i("WF://wallpaper", xo7Var);
        d26Var.fileApi.l("WF://wallpaper", xo7Var);
        d26Var.fileApi.i("WF://classic", xo7Var);
        d26Var.fileApi.l("WF://classic", xo7Var);
        d26Var.fileApi.i("WF://aod", xo7Var);
        d26Var.fileApi.l("WF://aod", xo7Var);
        d26Var.fileApi.i("WF://aod/sendPreview", xo7Var);
        d26Var.fileApi.l("WF://aod/sendPreview", xo7Var);
        d26Var.fileApi.i("WF://omoji", xo7Var);
        d26Var.fileApi.l("WF://omoji", xo7Var);
        d26Var.fileApi.i("WF://smallVideo", xo7Var);
        d26Var.fileApi.l("WF://smallVideo", xo7Var);
    }

    public xf3() {
    }
}
