package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListUserStyleSetting;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0013B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/b;", "", "", "id", "Landroid/graphics/drawable/Drawable;", "icon", "displayName", "", "isCurrent", "<init>", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "Landroid/graphics/drawable/Drawable;", "()Landroid/graphics/drawable/Drawable;", "d", "Z", "()Z", "e", "(Z)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class StyleGridData {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final Drawable icon;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String displayName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public boolean isCurrent;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/b$a;", "", "<init>", "()V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ListUserStyleSetting;", "styleSetting", "", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/b;", "b", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ListUserStyleSetting;)Ljava/util/List;", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsUserStyleSetting;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsUserStyleSetting;)Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nStyleGridView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleGridView.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridData$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n1869#2,2:180\n1869#2,2:182\n*S KotlinDebug\n*F\n+ 1 StyleGridView.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleGridData$Companion\n*L\n150#1:180,2\n166#1:182,2\n*E\n"})
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<StyleGridData> a(@NotNull ComplicationsUserStyleSetting styleSetting) {
            Intrinsics.checkNotNullParameter(styleSetting, "styleSetting");
            ArrayList arrayList = new ArrayList();
            ComplicationsStyleOption currentOption = styleSetting.getCurrentOption();
            for (ComplicationsStyleOption complicationsStyleOption : styleSetting.getOptions()) {
                arrayList.add(new StyleGridData(complicationsStyleOption.getZzb().toString(), complicationsStyleOption.getIcon(), complicationsStyleOption.getDisplayName(), Intrinsics.areEqual(currentOption.getZzb().toString(), complicationsStyleOption.getZzb().toString())));
            }
            return arrayList;
        }

        @NotNull
        public final List<StyleGridData> b(@NotNull ListUserStyleSetting styleSetting) {
            Intrinsics.checkNotNullParameter(styleSetting, "styleSetting");
            ArrayList arrayList = new ArrayList();
            ListStyleOption currentOption = styleSetting.getCurrentOption();
            for (ListStyleOption listStyleOption : styleSetting.getOptions()) {
                arrayList.add(new StyleGridData(listStyleOption.getZzb().toString(), listStyleOption.getIcon(), listStyleOption.getDisplayName(), Intrinsics.areEqual(currentOption.getZzb().toString(), listStyleOption.getZzb().toString())));
            }
            return arrayList;
        }

        public Companion() {
        }
    }

    public StyleGridData(@NotNull String id, @Nullable Drawable drawable, @NotNull String displayName, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.id = id;
        this.icon = drawable;
        this.displayName = displayName;
        this.isCurrent = z;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsCurrent() {
        return this.isCurrent;
    }

    public final void e(boolean z) {
        this.isCurrent = z;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StyleGridData)) {
            return false;
        }
        StyleGridData styleGridData = (StyleGridData) other;
        return Intrinsics.areEqual(this.id, styleGridData.id) && Intrinsics.areEqual(this.icon, styleGridData.icon) && Intrinsics.areEqual(this.displayName, styleGridData.displayName) && this.isCurrent == styleGridData.isCurrent;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        Drawable drawable = this.icon;
        return ((((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + this.displayName.hashCode()) * 31) + Boolean.hashCode(this.isCurrent);
    }

    @NotNull
    public String toString() {
        return "StyleGridData(id=" + this.id + ", icon=" + this.icon + ", displayName=" + this.displayName + ", isCurrent=" + this.isCurrent + ")";
    }
}
