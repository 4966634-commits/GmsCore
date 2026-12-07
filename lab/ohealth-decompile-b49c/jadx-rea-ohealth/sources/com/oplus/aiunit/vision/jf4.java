package com.oplus.aiunit.vision;

import android.text.SpannableString;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/base/share/SportShareDataBean;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/base/share/SportShareDataBean;)Ljava/lang/String;", "", "", "c", "(I)Z", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class jf4 {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String a(@NotNull SportShareDataBean sportShareDataBean) {
        Intrinsics.checkNotNullParameter(sportShareDataBean, "<this>");
        if (!TextUtils.isEmpty(sportShareDataBean.getDataTypes())) {
            return sportShareDataBean.getDataTypes();
        }
        Regex regex = new Regex("[()]");
        String mainInfo = sportShareDataBean.getMainInfo();
        if (mainInfo == null) {
            mainInfo = "";
        }
        sportShareDataBean.setMainInfo(mainInfo);
        String mainInfo2 = sportShareDataBean.getMainInfo();
        Intrinsics.checkNotNullExpressionValue(mainInfo2, "getMainInfo(...)");
        DataType dataType = new DataType(null, true, false, null, mainInfo2, 13, null);
        if (!c(sportShareDataBean.getSportMode())) {
            Regex regex2 = new Regex("\\d+");
            String mainInfo3 = sportShareDataBean.getMainInfo();
            Intrinsics.checkNotNullExpressionValue(mainInfo3, "getMainInfo(...)");
            if (regex2.containsMatchIn(mainInfo3)) {
                dataType.j(new SpannableString(sportShareDataBean.getMainInfo()));
            } else {
                dataType.h(sportShareDataBean.getMainInfo());
            }
        }
        List listMutableListOf = CollectionsKt.mutableListOf(dataType);
        b(regex, sportShareDataBean.getSubInfoLeft(), listMutableListOf);
        b(regex, sportShareDataBean.getSubInfoMiddle(), listMutableListOf);
        b(regex, sportShareDataBean.getSubInfoRight(), listMutableListOf);
        return ExpandKt.b(listMutableListOf);
    }

    public static final void b(Regex regex, String str, List<DataType> list) {
        if (str == null || str.length() == 0) {
            return;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"\n"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 2) {
            String str2 = (String) listSplit$default.get(0);
            List<String> listSplit = regex.split((CharSequence) listSplit$default.get(1), 0);
            if (listSplit.size() >= 2) {
                list.add(new DataType(listSplit.get(0), false, true, listSplit.get(1), str2, 2, null));
            } else {
                list.add(new DataType(listSplit.get(0), false, true, null, str2, 10, null));
            }
        }
    }

    public static final boolean c(int i) {
        return i == 9 || i == 12;
    }
}
