package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import com.google.android.libraries.wear.companion.notification.parser.Message;
import com.google.android.libraries.wear.companion.notification.parser.MessagingStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfbb implements MessagingStyle {
    public static final zzfba zza = new zzfba(null);
    private final CharSequence zzb;
    private final CharSequence zzc;
    private final String zzd;
    private final Bitmap zze;
    private final List zzf;
    private final boolean zzg;

    public zzfbb(CharSequence charSequence, CharSequence charSequence2, String str, Bitmap bitmap, List messages, boolean z) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.zzb = charSequence;
        this.zzc = charSequence2;
        this.zzd = str;
        this.zze = bitmap;
        this.zzf = messages;
        this.zzg = z;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.MessagingStyle
    public final CharSequence getDeviceUser() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.MessagingStyle
    public final Bitmap getDeviceUserAvatar() {
        return this.zze;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.MessagingStyle
    public final String getDeviceUserKey() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.MessagingStyle
    public final List<Message> getMessages() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.MessagingStyle
    public final CharSequence getTitle() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.MessagingStyle
    public final boolean isGroupConversation() {
        return this.zzg;
    }
}
