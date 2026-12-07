package com.heytap.common.util;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\t\u001a7\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\b\u0010\t\u001aG\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0002¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000e\u001a\u00020\u0005*\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"", "Lokhttp3/httpdns/IpInfo;", "ipList", "Lkotlin/Function1;", "", "", DBAssessmentRecord.EXTRA, "", "c", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "index", "totalWeight", "b", "(Ljava/util/List;IILkotlin/jvm/functions/Function1;)Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lokhttp3/httpdns/IpInfo;Lkotlin/jvm/functions/Function1;)I", "common_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class RandomUtilKt {
    public static final int a(IpInfo ipInfo, Function1<? super String, Integer> function1) {
        return Math.max(0, ipInfo.getWeight() + function1.invoke(ipInfo.getIp()).intValue());
    }

    public static final List<IpInfo> b(List<IpInfo> list, int i, int i2, Function1<? super String, Integer> function1) {
        int size = list.size();
        if (i < size) {
            int iNextInt = new Random().nextInt(Math.max(1, i2)) + 1;
            int iA = 0;
            for (int i3 = i; i3 < size; i3++) {
                IpInfo ipInfo = list.get(i3);
                iA += a(ipInfo, function1);
                if (iA >= iNextInt) {
                    list.remove(i3);
                    list.add(i, ipInfo);
                    return b(list, i + 1, i2 - a(ipInfo, function1), function1);
                }
            }
        }
        return list;
    }

    @NotNull
    public static final List<IpInfo> c(@NotNull List<IpInfo> ipList, @NotNull Function1<? super String, Integer> extra) {
        Intrinsics.checkNotNullParameter(ipList, "ipList");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (ipList.isEmpty()) {
            return new ArrayList();
        }
        if (ipList.size() == 1) {
            return ipList;
        }
        Iterator<T> it = ipList.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += a((IpInfo) it.next(), extra);
        }
        return b(ipList, 0, iA, extra);
    }

    public static /* synthetic */ List d(List list, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1<String, Integer>() { // from class: com.heytap.common.util.RandomUtilKt$randomWeight$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final int invoke2(@NotNull String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return 0;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Integer invoke(String str) {
                    return Integer.valueOf(invoke2(str));
                }
            };
        }
        return c(list, function1);
    }
}
