package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.handler.NotificationBridgeBehavior;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzeoz {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[NotificationBridgeBehavior.values().length];
        try {
            iArr[NotificationBridgeBehavior.QUEUE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NotificationBridgeBehavior.SEND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NotificationBridgeBehavior.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[NotificationBridgeBehavior.DISCARD.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        zza = iArr;
    }
}
