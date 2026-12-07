package com.google.android.gms.internal.wear_companion;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import androidx.core.app.RemoteInput;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.google.android.libraries.wear.companion.notification.offloading.NotificationOffloadingModel;
import com.google.android.libraries.wear.companion.notification.parser.MessagingStyle;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;
import com.heytap.accessory.constant.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzexv implements zzeop {
    private final Context zza;
    private final zzeps zzb;
    private final zzgcu zzc;
    private final zzfcf zzd;
    private final zzesr zze;
    private final zzete zzf;
    private final zzdsj zzg;
    private final NotificationOffloadingModel zzh;
    private final zzbpj zzi;
    private final Set zzj;

    public zzexv(Context context, zzeps notificationStyleExtractor, zzgcu appsModel, zzfcf notificationImportanceModel, zzesr notificationActionCache, zzete notificationImageProcessor, zzdsj config, NotificationOffloadingModel offloadingModel, zzbpj eventLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationStyleExtractor, "notificationStyleExtractor");
        Intrinsics.checkNotNullParameter(appsModel, "appsModel");
        Intrinsics.checkNotNullParameter(notificationImportanceModel, "notificationImportanceModel");
        Intrinsics.checkNotNullParameter(notificationActionCache, "notificationActionCache");
        Intrinsics.checkNotNullParameter(notificationImageProcessor, "notificationImageProcessor");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(offloadingModel, "offloadingModel");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        this.zza = context;
        this.zzb = notificationStyleExtractor;
        this.zzc = appsModel;
        this.zzd = notificationImportanceModel;
        this.zze = notificationActionCache;
        this.zzf = notificationImageProcessor;
        this.zzg = config;
        this.zzh = offloadingModel;
        this.zzi = eventLogger;
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.provider.Telephony.SMS_CB_RECEIVED"), 131072);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        List<ResolveInfo> list = listQueryIntentActivities;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
        }
        this.zzj = CollectionsKt.toSet(arrayList);
    }

    private final List zzc(List list, NotificationStyle notificationStyle, boolean z) {
        boolean z2 = false;
        if (notificationStyle instanceof MessagingStyle) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (new NotificationCompat.Action.WearableExtender((NotificationCompat.Action) it.next()).getHintDisplayActionInline()) {
                        z2 = true;
                        break;
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzfbj zzfbjVarZzd = zzd((NotificationCompat.Action) it2.next(), z2, z);
            if (zzfbjVarZzd != null) {
                arrayList.add(zzfbjVarZzd);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final zzfbj zzd(NotificationCompat.Action action, boolean z, boolean z2) {
        boolean hintDisplayActionInline;
        boolean z3;
        Bundle bundle;
        zzfbo zzfboVar;
        zzfbj zzfbjVar;
        CharSequence title;
        PendingIntent actionIntent;
        boolean z4;
        RemoteInput[] remoteInputs;
        NotificationCompat.Action.WearableExtender wearableExtender = new NotificationCompat.Action.WearableExtender(action);
        if (!z) {
            hintDisplayActionInline = wearableExtender.getHintDisplayActionInline();
        } else {
            if (action.getRemoteInputs() == null) {
                z3 = false;
                Bundle extras = action.getExtras();
                Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
                bundle = extras.getBundle("com.google.android.wearable.preview.extra.REMOTE_INTENT");
                if (bundle == null) {
                    int i = bundle.getInt("type");
                    String string = bundle.getString(Constants.EXTRA_INTENT_ACTION);
                    String string2 = bundle.getString("packageName");
                    zzfboVar = (i == 0 || string == null || string2 == null) ? null : new zzfbo(i, string, string2, bundle.getBundle("extras"), bundle.getInt("flags"));
                }
                boolean z5 = extras.getBoolean("com.google.android.wearable.preview.extra.REMOTE_CONTENT_INTENT", false);
                zzfbjVar = null;
                title = action.getTitle();
                if (title != null && (actionIntent = action.getActionIntent()) != null) {
                    if (z2) {
                        z4 = z5;
                    } else if (!z5) {
                        z4 = false;
                    }
                    String strZzf = zzf(actionIntent);
                    boolean allowGeneratedReplies = action.getAllowGeneratedReplies();
                    List listZze = zze(action);
                    remoteInputs = action.getRemoteInputs();
                    if (remoteInputs != null || (listEmptyList = ArraysKt.asList(remoteInputs)) == null) {
                        List listEmptyList = CollectionsKt.emptyList();
                    }
                    zzfbjVar = new zzfbj(title, actionIntent, strZzf, allowGeneratedReplies, listZze, listEmptyList, z3, zzfboVar, z4);
                }
                return zzfbjVar;
            }
            hintDisplayActionInline = true;
        }
        z3 = hintDisplayActionInline;
        Bundle extras2 = action.getExtras();
        Intrinsics.checkNotNullExpressionValue(extras2, "getExtras(...)");
        bundle = extras2.getBundle("com.google.android.wearable.preview.extra.REMOTE_INTENT");
        if (bundle == null) {
        }
        boolean z52 = extras2.getBoolean("com.google.android.wearable.preview.extra.REMOTE_CONTENT_INTENT", false);
        zzfbjVar = null;
        title = action.getTitle();
        if (title != null) {
            if (z2) {
            }
            String strZzf2 = zzf(actionIntent);
            boolean allowGeneratedReplies2 = action.getAllowGeneratedReplies();
            List listZze2 = zze(action);
            remoteInputs = action.getRemoteInputs();
            if (remoteInputs != null) {
                List listEmptyList2 = CollectionsKt.emptyList();
                zzfbjVar = new zzfbj(title, actionIntent, strZzf2, allowGeneratedReplies2, listZze2, listEmptyList2, z3, zzfboVar, z4);
            }
        }
        return zzfbjVar;
    }

    private final List zze(NotificationCompat.Action action) {
        List listEmptyList;
        ArrayList arrayList = new ArrayList();
        RemoteInput[] remoteInputs = action.getRemoteInputs();
        if (remoteInputs != null) {
            for (RemoteInput remoteInput : remoteInputs) {
                CharSequence[] choices = remoteInput.getChoices();
                if ((choices == null || choices.length == 0) && !remoteInput.getAllowFreeFormInput()) {
                    String str = zzexw.zza;
                    if (Log.isLoggable(str, 5)) {
                        Iterator<String> it = StringsKt.chunked("Ignoring remote input that has no choices and doesn't allow free form inputresultKey= ".concat(String.valueOf(remoteInput.getResultKey())), 4064 - str.length()).iterator();
                        while (it.hasNext()) {
                            Log.w(str, it.next());
                        }
                    }
                } else {
                    String resultKey = remoteInput.getResultKey();
                    Intrinsics.checkNotNullExpressionValue(resultKey, "getResultKey(...)");
                    CharSequence label = remoteInput.getLabel();
                    CharSequence[] choices2 = remoteInput.getChoices();
                    if (choices2 == null || (listEmptyList = ArraysKt.asList(choices2)) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    arrayList.add(new zzfbn(resultKey, label, listEmptyList, remoteInput.getAllowFreeFormInput()));
                }
            }
        }
        return arrayList;
    }

    private final String zzf(PendingIntent pendingIntent) {
        String strZzh = this.zze.zzh(pendingIntent);
        if (strZzh != null) {
            return strZzh;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzeop
    @WorkerThread
    public final zzfbl zza(StatusBarNotification sbn, NotificationListenerService.Ranking ranking, long j, boolean z) {
        Drawable drawableLoadDrawable;
        Bitmap bitmapZzc;
        int i;
        long postTime;
        Drawable drawableLoadDrawable2;
        Bitmap bitmap;
        Bitmap bitmapZzc2;
        String str;
        boolean z2;
        boolean z3;
        zzfbh zzfbhVar;
        boolean zZza;
        PendingIntent pendingIntent;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        zzeps zzepsVar = this.zzb;
        NotificationStyle notificationStyleZza = zzepsVar.zza(sbn, ranking);
        Notification notification = sbn.getNotification();
        zzfbi zzfbiVar = (notification == null || (pendingIntent = notification.contentIntent) == null) ? null : new zzfbi(zzf(pendingIntent), pendingIntent);
        ArrayList arrayList = new ArrayList();
        int actionCount = NotificationCompat.getActionCount(sbn.getNotification());
        for (int i2 = 0; i2 < actionCount; i2++) {
            NotificationCompat.Action action = NotificationCompat.getAction(sbn.getNotification(), i2);
            Intrinsics.checkNotNull(action);
            arrayList.add(action);
        }
        NotificationCompat.WearableExtender wearableExtender = new NotificationCompat.WearableExtender(sbn.getNotification());
        Icon smallIcon = sbn.getNotification().getSmallIcon();
        zzexu zzexuVar = (smallIcon == null || (drawableLoadDrawable = smallIcon.loadDrawable(this.zza)) == null || (bitmapZzc = this.zzf.zzc(drawableLoadDrawable, zzetf.zzb)) == null) ? null : new zzexu(bitmapZzc, (drawableLoadDrawable instanceof VectorDrawableCompat) || Intrinsics.areEqual("android.graphics.drawable.VectorDrawable", drawableLoadDrawable.getClass().getName()));
        boolean zZza2 = this.zzd.zza(sbn, ranking);
        Boolean currentValue = this.zzh.isOffloading().getCurrentValue();
        boolean z4 = currentValue != null && currentValue.booleanValue() && this.zzg.getZze();
        zzgcu zzgcuVar = this.zzc;
        String packageName = sbn.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String strZzd = zzgcuVar.zzd(packageName, sbn.getUser());
        if (strZzd == null) {
            zzbpj.zzb(this.zzi, zzcoc.zzh, null, 0L, 6, null);
        }
        int id = sbn.getId();
        String key = sbn.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        String groupKey = sbn.getGroupKey();
        Intrinsics.checkNotNullExpressionValue(groupKey, "getGroupKey(...)");
        boolean zIsGroupSummary = NotificationCompat.isGroupSummary(sbn.getNotification());
        String tag = sbn.getTag();
        CharSequence charSequence = sbn.getNotification().extras.getCharSequence(NotificationCompat.EXTRA_TITLE);
        if (sbn.getNotification().extras.getBoolean(NotificationCompat.EXTRA_SHOW_WHEN)) {
            i = id;
            postTime = sbn.getNotification().when;
        } else {
            i = id;
            postTime = sbn.getPostTime();
        }
        long postTime2 = sbn.getPostTime();
        long j2 = postTime;
        String packageName2 = sbn.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName2, "getPackageName(...)");
        int i3 = sbn.getNotification().flags;
        int userId = sbn.getUserId();
        String group = sbn.getNotification().getGroup();
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        boolean z5 = !Intrinsics.areEqual(sbn.getUser(), Process.myUserHandle());
        UserHandle user = this.zzg.getZzd() ? sbn.getUser() : null;
        String packageName3 = sbn.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName3, "getPackageName(...)");
        Drawable drawableZzc = zzgcuVar.zzc(packageName3, user);
        Bitmap bitmapZzc3 = drawableZzc == null ? null : this.zzf.zzc(drawableZzc, zzetf.zza);
        Bitmap bitmapZza = zzexuVar != null ? zzexuVar.zza() : null;
        boolean zZzb = zzexuVar != null ? zzexuVar.zzb() : false;
        Icon largeIcon = sbn.getNotification().getLargeIcon();
        if (largeIcon == null || (drawableLoadDrawable2 = largeIcon.loadDrawable(this.zza)) == null) {
            bitmap = bitmapZzc3;
            bitmapZzc2 = null;
        } else {
            bitmap = bitmapZzc3;
            bitmapZzc2 = this.zzf.zzc(drawableLoadDrawable2, zzetf.zzc);
        }
        int i4 = sbn.getNotification().color;
        if ((sbn.getNotification().flags & 8) != 0) {
            str = tag;
            z2 = true;
        } else {
            str = tag;
            z2 = false;
        }
        int groupAlertBehavior = sbn.getNotification().getGroupAlertBehavior();
        String bridgeTag = wearableExtender.getBridgeTag();
        CharSequence subText = NotificationCompat.getSubText(sbn.getNotification());
        List listZzc = zzc(arrayList, notificationStyleZza, z4);
        List<NotificationCompat.Action> actions = wearableExtender.getActions();
        Bitmap bitmap2 = bitmapZzc2;
        Intrinsics.checkNotNullExpressionValue(actions, "getActions(...)");
        List listZzc2 = zzc(actions, notificationStyleZza, z4);
        boolean zContains = this.zzj.contains(sbn.getPackageName());
        String str2 = sbn.getNotification().category;
        boolean z6 = sbn.getNotification().extras.getBoolean(NotificationCompat.EXTRA_SHOW_WHEN);
        int i5 = true != zZza2 ? 0 : 2;
        NotificationChannel channel = ranking != null ? ranking.getChannel() : null;
        if (channel != null) {
            String id2 = channel.getId();
            z3 = zContains;
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            zzfbhVar = new zzfbh(id2, channel.getImportance(), channel.getSound() != null, channel.shouldVibrate(), channel.getVibrationPattern());
        } else {
            z3 = zContains;
            zzfbhVar = null;
        }
        Notification notification2 = sbn.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification2, "getNotification(...)");
        String strZzb = zzepsVar.zzb(notification2);
        boolean z7 = sbn.getNotification().extras.getBoolean(NotificationCompat.EXTRA_SHOW_CHRONOMETER);
        boolean z8 = sbn.getNotification().extras.getBoolean(NotificationCompat.EXTRA_CHRONOMETER_COUNT_DOWN);
        int i6 = Build.VERSION.SDK_INT;
        String shortCriticalText = i6 >= 36 ? sbn.getNotification().getShortCriticalText() : null;
        boolean z9 = i6 >= 36 && (sbn.getNotification().flags & 262144) != 0;
        if (i6 >= 36) {
            zZza = sbn.getNotification().hasPromotableCharacteristics();
        } else {
            zzevm zzevmVar = zzevm.zza;
            Notification notification3 = sbn.getNotification();
            Intrinsics.checkNotNullExpressionValue(notification3, "getNotification(...)");
            zZza = zzevmVar.zza(notification3);
        }
        return new zzfbl(i, key, groupKey, zIsGroupSummary, str, charSequence, j2, postTime2, packageName2, strZzd, i3, userId, group, z5, bitmap, bitmapZza, zZzb, bitmap2, i4, zZza2, z2, Integer.valueOf(groupAlertBehavior), bridgeTag, subText, notificationStyleZza, zzfbiVar, listZzc, listZzc2, z3, false, str2, j, z6, i5, zzfbhVar, strZzb, z7, z8, shortCriticalText, z9, zZza);
    }
}
