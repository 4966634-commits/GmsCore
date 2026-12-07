package com.google.android.libraries.wear.companion.connectionparams;

import android.net.Uri;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001:\u0001\fR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/connectionparams/ConnectionParams;", "", "allowedDataItemFilters", "", "Lcom/google/android/libraries/wear/companion/connectionparams/ConnectionParams$DataItemFilter;", "getAllowedDataItemFilters", "()Ljava/util/List;", "allowedCapabilities", "", "getAllowedCapabilities", "allowedPackages", "getAllowedPackages", "DataItemFilter", "java.com.google.android.libraries.wear.companion.connectionparams_connectionparams"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface ConnectionParams {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\nR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/connectionparams/ConnectionParams$DataItemFilter;", "", "uri", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "filterType", "Lcom/google/android/libraries/wear/companion/connectionparams/ConnectionParams$DataItemFilter$FilterType;", "getFilterType", "()Lcom/google/android/libraries/wear/companion/connectionparams/ConnectionParams$DataItemFilter$FilterType;", "FilterType", "java.com.google.android.libraries.wear.companion.connectionparams_connectionparams"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public interface DataItemFilter {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/connectionparams/ConnectionParams$DataItemFilter$FilterType;", "", "<init>", "(Ljava/lang/String;I)V", "FILTER_LITERAL", "FILTER_PREFIX", "java.com.google.android.libraries.wear.companion.connectionparams_connectionparams"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @PublicApi
        public static final class FilterType {
            public static final FilterType FILTER_LITERAL;
            public static final FilterType FILTER_PREFIX;
            private static final /* synthetic */ FilterType[] zza;
            private static final /* synthetic */ EnumEntries zzb;

            static {
                FilterType filterType = new FilterType("FILTER_LITERAL", 0);
                FILTER_LITERAL = filterType;
                FilterType filterType2 = new FilterType("FILTER_PREFIX", 1);
                FILTER_PREFIX = filterType2;
                FilterType[] filterTypeArr = {filterType, filterType2};
                zza = filterTypeArr;
                zzb = EnumEntriesKt.enumEntries(filterTypeArr);
            }

            private FilterType(String str, int i) {
            }

            public static EnumEntries<FilterType> getEntries() {
                return zzb;
            }

            public static FilterType valueOf(String str) {
                return (FilterType) Enum.valueOf(FilterType.class, str);
            }

            public static FilterType[] values() {
                return (FilterType[]) zza.clone();
            }
        }

        FilterType getFilterType();

        Uri getUri();
    }

    List<String> getAllowedCapabilities();

    List<DataItemFilter> getAllowedDataItemFilters();

    List<String> getAllowedPackages();
}
