package com.google.android.libraries.wear.companion.watchfaces;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchfaces/TransferAction;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "ACTION_OPEN_EDITOR", "ACTION_OPEN_PHOTO_PICKER", "Companion", "java.com.google.android.libraries.wear.companion.watchfaces_watchfaces"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TransferAction {
    public static final TransferAction ACTION_OPEN_EDITOR;
    public static final TransferAction ACTION_OPEN_PHOTO_PICKER;
    public static final TransferAction UNKNOWN;
    private static final /* synthetic */ TransferAction[] zzb;
    private static final /* synthetic */ EnumEntries zzc;
    private final int zza;

    static {
        TransferAction transferAction = new TransferAction("UNKNOWN", 0, 0);
        UNKNOWN = transferAction;
        TransferAction transferAction2 = new TransferAction("ACTION_OPEN_EDITOR", 1, 1);
        ACTION_OPEN_EDITOR = transferAction2;
        TransferAction transferAction3 = new TransferAction("ACTION_OPEN_PHOTO_PICKER", 2, 2);
        ACTION_OPEN_PHOTO_PICKER = transferAction3;
        TransferAction[] transferActionArr = {transferAction, transferAction2, transferAction3};
        zzb = transferActionArr;
        zzc = EnumEntriesKt.enumEntries(transferActionArr);
        INSTANCE = new Companion(null);
    }

    private TransferAction(String str, int i, int i2) {
        this.zza = i2;
    }

    public static EnumEntries<TransferAction> getEntries() {
        return zzc;
    }

    public static TransferAction valueOf(String str) {
        return (TransferAction) Enum.valueOf(TransferAction.class, str);
    }

    public static TransferAction[] values() {
        return (TransferAction[]) zzb.clone();
    }

    /* renamed from: getValue, reason: from getter */
    public final int getZza() {
        return this.zza;
    }
}
