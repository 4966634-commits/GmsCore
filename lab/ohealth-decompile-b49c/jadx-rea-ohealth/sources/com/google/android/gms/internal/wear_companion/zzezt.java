package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle;
import com.google.android.libraries.wear.companion.notification.parser.BigTextStyle;
import com.google.android.libraries.wear.companion.notification.parser.CustomStyle;
import com.google.android.libraries.wear.companion.notification.parser.InboxStyle;
import com.google.android.libraries.wear.companion.notification.parser.NotificationStyle;
import com.google.android.libraries.wear.companion.notification.parser.ParsedNotificationAction;
import com.google.android.libraries.wear.companion.notification.parser.Point;
import com.google.android.libraries.wear.companion.notification.parser.ProgressStyle;
import com.google.android.libraries.wear.companion.notification.parser.Segment;
import com.google.android.libraries.wear.companion.notification.parser.StandardStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzezt {
    private zzezt() {
        throw null;
    }

    private final int zzb(Bitmap bitmap) {
        return Arrays.hashCode(zzche.zza.zzd(bitmap, 100));
    }

    private final List zzc(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ParsedNotificationAction) it.next()).getIntentId());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzezu zza(zzfbl parsedNotification) {
        CharSequence charSequence;
        CharSequence body;
        boolean z;
        CharSequence charSequence2;
        CharSequence charSequenceJoinToString$default;
        CharSequence charSequence3;
        CharSequence bigTitle;
        Bitmap largeIconBitmap;
        Bitmap progressEndIconBitmap;
        Bitmap progressStartIconBitmap;
        Bitmap progressTrackerIconBitmap;
        Intrinsics.checkNotNullParameter(parsedNotification, "parsedNotification");
        zzixb zzixbVarZza = zzezk.zza(parsedNotification);
        NotificationStyle style = parsedNotification.getStyle();
        boolean z2 = style instanceof ProgressStyle;
        if (z2) {
            body = ((ProgressStyle) style).getBody();
        } else if (style instanceof BigTextStyle) {
            body = ((BigTextStyle) style).getBody();
        } else if (style instanceof InboxStyle) {
            body = ((InboxStyle) style).getBody();
        } else if (style instanceof BigPictureStyle) {
            body = ((BigPictureStyle) style).getBody();
        } else if (style instanceof StandardStyle) {
            body = ((StandardStyle) style).getBody();
        } else {
            if (!(style instanceof CustomStyle)) {
                charSequence = null;
                z = style instanceof BigTextStyle;
                if (!z) {
                    charSequenceJoinToString$default = ((BigTextStyle) style).getBigText();
                } else {
                    if (!(style instanceof InboxStyle)) {
                        charSequence2 = null;
                        if (z) {
                            bigTitle = ((BigTextStyle) style).getBigTitle();
                        } else if (style instanceof InboxStyle) {
                            bigTitle = ((InboxStyle) style).getBigTitle();
                        } else {
                            if (!(style instanceof BigPictureStyle)) {
                                charSequence3 = null;
                                CharSequence summary = !(style instanceof BigPictureStyle) ? ((BigPictureStyle) style).getSummary() : null;
                                Boolean boolValueOf = !z2 ? Boolean.valueOf(((ProgressStyle) style).isProgressIndeterminate()) : null;
                                List<Segment> progressSegments = !z2 ? ((ProgressStyle) style).getProgressSegments() : null;
                                List<Point> progressPoints = !z2 ? ((ProgressStyle) style).getProgressPoints() : null;
                                Integer numValueOf = !z2 ? Integer.valueOf(((ProgressStyle) style).getProgress()) : null;
                                Integer numValueOf2 = !z2 ? Integer.valueOf(((ProgressStyle) style).getProgressMax()) : null;
                                Boolean boolValueOf2 = !z2 ? Boolean.valueOf(((ProgressStyle) style).isStyledByProgress()) : null;
                                Integer numValueOf3 = (z2 || (progressTrackerIconBitmap = ((ProgressStyle) style).getProgressTrackerIconBitmap()) == null) ? null : Integer.valueOf(zzb(progressTrackerIconBitmap));
                                Integer numValueOf4 = (z2 || (progressStartIconBitmap = ((ProgressStyle) style).getProgressStartIconBitmap()) == null) ? null : Integer.valueOf(zzb(progressStartIconBitmap));
                                Integer numValueOf5 = (z2 || (progressEndIconBitmap = ((ProgressStyle) style).getProgressEndIconBitmap()) == null) ? null : Integer.valueOf(zzb(progressEndIconBitmap));
                                String key = parsedNotification.getKey();
                                Integer numValueOf6 = null;
                                CharSequence subText = parsedNotification.getSubText();
                                int color = parsedNotification.getColor();
                                long whenTimeMillis = parsedNotification.getWhenTimeMillis();
                                boolean showWhen = parsedNotification.getShowWhen();
                                Bitmap smallIconBitmap = parsedNotification.getSmallIconBitmap();
                                Integer numValueOf7 = smallIconBitmap == null ? Integer.valueOf(zzb(smallIconBitmap)) : null;
                                largeIconBitmap = parsedNotification.getLargeIconBitmap();
                                if (largeIconBitmap != null) {
                                    numValueOf6 = Integer.valueOf(zzb(largeIconBitmap));
                                }
                                return new zzezu(key, subText, color, whenTimeMillis, showWhen, numValueOf7, numValueOf6, zzc(parsedNotification.getActions()), zzc(parsedNotification.getWearableActions()), parsedNotification.zzb(), parsedNotification.zzc(), parsedNotification.zzd(), parsedNotification.zzf(), zzixbVarZza, charSequence, charSequence2, charSequence3, summary, boolValueOf, progressSegments, progressPoints, numValueOf, numValueOf2, boolValueOf2, numValueOf3, numValueOf4, numValueOf5);
                            }
                            bigTitle = ((BigPictureStyle) style).getBigTitle();
                        }
                        charSequence3 = bigTitle;
                        if (!(style instanceof BigPictureStyle)) {
                        }
                        if (!z2) {
                        }
                        if (!z2) {
                        }
                        if (!z2) {
                        }
                        if (!z2) {
                        }
                        if (!z2) {
                        }
                        if (!z2) {
                        }
                        if (z2) {
                        }
                        if (z2) {
                        }
                        if (z2) {
                        }
                        String key2 = parsedNotification.getKey();
                        Integer numValueOf62 = null;
                        CharSequence subText2 = parsedNotification.getSubText();
                        int color2 = parsedNotification.getColor();
                        long whenTimeMillis2 = parsedNotification.getWhenTimeMillis();
                        boolean showWhen2 = parsedNotification.getShowWhen();
                        Bitmap smallIconBitmap2 = parsedNotification.getSmallIconBitmap();
                        if (smallIconBitmap2 == null) {
                        }
                        largeIconBitmap = parsedNotification.getLargeIconBitmap();
                        if (largeIconBitmap != null) {
                        }
                        return new zzezu(key2, subText2, color2, whenTimeMillis2, showWhen2, numValueOf7, numValueOf62, zzc(parsedNotification.getActions()), zzc(parsedNotification.getWearableActions()), parsedNotification.zzb(), parsedNotification.zzc(), parsedNotification.zzd(), parsedNotification.zzf(), zzixbVarZza, charSequence, charSequence2, charSequence3, summary, boolValueOf, progressSegments, progressPoints, numValueOf, numValueOf2, boolValueOf2, numValueOf3, numValueOf4, numValueOf5);
                    }
                    charSequenceJoinToString$default = CollectionsKt.joinToString$default(((InboxStyle) style).getTexts(), "\n\n", null, null, 0, null, null, 62, null);
                }
                charSequence2 = charSequenceJoinToString$default;
                if (z) {
                }
                charSequence3 = bigTitle;
                if (!(style instanceof BigPictureStyle)) {
                }
                if (!z2) {
                }
                if (!z2) {
                }
                if (!z2) {
                }
                if (!z2) {
                }
                if (!z2) {
                }
                if (!z2) {
                }
                if (z2) {
                }
                if (z2) {
                }
                if (z2) {
                }
                String key22 = parsedNotification.getKey();
                Integer numValueOf622 = null;
                CharSequence subText22 = parsedNotification.getSubText();
                int color22 = parsedNotification.getColor();
                long whenTimeMillis22 = parsedNotification.getWhenTimeMillis();
                boolean showWhen22 = parsedNotification.getShowWhen();
                Bitmap smallIconBitmap22 = parsedNotification.getSmallIconBitmap();
                if (smallIconBitmap22 == null) {
                }
                largeIconBitmap = parsedNotification.getLargeIconBitmap();
                if (largeIconBitmap != null) {
                }
                return new zzezu(key22, subText22, color22, whenTimeMillis22, showWhen22, numValueOf7, numValueOf622, zzc(parsedNotification.getActions()), zzc(parsedNotification.getWearableActions()), parsedNotification.zzb(), parsedNotification.zzc(), parsedNotification.zzd(), parsedNotification.zzf(), zzixbVarZza, charSequence, charSequence2, charSequence3, summary, boolValueOf, progressSegments, progressPoints, numValueOf, numValueOf2, boolValueOf2, numValueOf3, numValueOf4, numValueOf5);
            }
            body = ((CustomStyle) style).getBody();
        }
        charSequence = body;
        z = style instanceof BigTextStyle;
        if (!z) {
        }
        charSequence2 = charSequenceJoinToString$default;
        if (z) {
        }
        charSequence3 = bigTitle;
        if (!(style instanceof BigPictureStyle)) {
        }
        if (!z2) {
        }
        if (!z2) {
        }
        if (!z2) {
        }
        if (!z2) {
        }
        if (!z2) {
        }
        if (!z2) {
        }
        if (z2) {
        }
        if (z2) {
        }
        if (z2) {
        }
        String key222 = parsedNotification.getKey();
        Integer numValueOf6222 = null;
        CharSequence subText222 = parsedNotification.getSubText();
        int color222 = parsedNotification.getColor();
        long whenTimeMillis222 = parsedNotification.getWhenTimeMillis();
        boolean showWhen222 = parsedNotification.getShowWhen();
        Bitmap smallIconBitmap222 = parsedNotification.getSmallIconBitmap();
        if (smallIconBitmap222 == null) {
        }
        largeIconBitmap = parsedNotification.getLargeIconBitmap();
        if (largeIconBitmap != null) {
        }
        return new zzezu(key222, subText222, color222, whenTimeMillis222, showWhen222, numValueOf7, numValueOf6222, zzc(parsedNotification.getActions()), zzc(parsedNotification.getWearableActions()), parsedNotification.zzb(), parsedNotification.zzc(), parsedNotification.zzd(), parsedNotification.zzf(), zzixbVarZza, charSequence, charSequence2, charSequence3, summary, boolValueOf, progressSegments, progressPoints, numValueOf, numValueOf2, boolValueOf2, numValueOf3, numValueOf4, numValueOf5);
    }

    public /* synthetic */ zzezt(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
