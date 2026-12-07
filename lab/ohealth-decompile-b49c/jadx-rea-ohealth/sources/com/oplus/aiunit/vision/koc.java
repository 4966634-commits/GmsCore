package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class koc {
    public static boolean a() {
        return hnh.m("sp_music_transfer").h("key_shown_battery_low_dialog", false);
    }

    public static boolean b() {
        return hnh.m("sp_music_transfer").h("key_shown_new_user_guide", false);
    }

    public static void c() {
        hnh.m("sp_music_transfer").D("key_shown_battery_low_dialog", true);
    }

    public static void d() {
        hnh.m("sp_music_transfer").D("key_shown_new_user_guide", true);
    }
}
