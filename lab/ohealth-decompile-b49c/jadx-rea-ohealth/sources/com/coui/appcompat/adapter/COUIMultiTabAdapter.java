package com.coui.appcompat.adapter;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.LayoutRes;
import androidx.fragment.app.Fragment;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter;
import com.heytap.databaseengine.model.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/coui/appcompat/adapter/COUIMultiTabAdapter;", "Lcom/coui/appcompat/viewpager/adapter/COUIFragmentStateAdapter;", "Landroidx/fragment/app/Fragment;", "fragment", "Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TableItemData;", "tableItemData", "<init>", "(Landroidx/fragment/app/Fragment;Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TableItemData;)V", "", "getItemCount", "()I", "position", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "q", "Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TableItemData;", "getTableItemData", "()Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TableItemData;", "setTableItemData", "(Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TableItemData;)V", "ItemType", "TabData", "TableItemData", "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public class COUIMultiTabAdapter extends COUIFragmentStateAdapter {

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public TableItemData tableItemData;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$ItemType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "Content", "List", "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum ItemType {
        Content(0),
        List(1);

        private final int value;

        ItemType(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0001/B+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJ:\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fJ \u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b\u0007\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b&\u0010\fR$\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TabData;", "Landroid/os/Parcelable;", "", "resourceId", "", "name", "", "isRedDot", "pointNum", "<init>", "(ILjava/lang/String;ZI)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "copy", "(ILjava/lang/String;ZI)Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TabData;", "toString", "hashCode", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getResourceId", "Ljava/lang/String;", "getName", "Z", "getPointNum", "Landroid/graphics/drawable/Drawable;", "tabViewBackground", "Landroid/graphics/drawable/Drawable;", "getTabViewBackground", "()Landroid/graphics/drawable/Drawable;", "setTabViewBackground", "(Landroid/graphics/drawable/Drawable;)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class TabData implements Parcelable {
        private final boolean isRedDot;

        @Nullable
        private final String name;
        private final int pointNum;
        private final int resourceId;

        @Nullable
        private Drawable tabViewBackground;

        @NotNull
        public static final Parcelable.Creator<TabData> CREATOR = new b();

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class b implements Parcelable.Creator<TabData> {
            @Override // android.os.Parcelable.Creator
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TabData createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new TabData(parcel.readInt(), parcel.readString(), parcel.readInt() != 0, parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TabData[] newArray(int i) {
                return new TabData[i];
            }
        }

        public TabData(@LayoutRes int i, @Nullable String str, boolean z, int i2) {
            this.resourceId = i;
            this.name = str;
            this.isRedDot = z;
            this.pointNum = i2;
        }

        public static /* synthetic */ TabData copy$default(TabData tabData, int i, String str, boolean z, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = tabData.resourceId;
            }
            if ((i3 & 2) != 0) {
                str = tabData.name;
            }
            if ((i3 & 4) != 0) {
                z = tabData.isRedDot;
            }
            if ((i3 & 8) != 0) {
                i2 = tabData.pointNum;
            }
            return tabData.copy(i, str, z, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getResourceId() {
            return this.resourceId;
        }

        @Nullable
        /* renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsRedDot() {
            return this.isRedDot;
        }

        /* renamed from: component4, reason: from getter */
        public final int getPointNum() {
            return this.pointNum;
        }

        @NotNull
        public final TabData copy(@LayoutRes int resourceId, @Nullable String name, boolean isRedDot, int pointNum) {
            return new TabData(resourceId, name, isRedDot, pointNum);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TabData)) {
                return false;
            }
            TabData tabData = (TabData) other;
            return this.resourceId == tabData.resourceId && Intrinsics.areEqual(this.name, tabData.name) && this.isRedDot == tabData.isRedDot && this.pointNum == tabData.pointNum;
        }

        @Nullable
        public final String getName() {
            return this.name;
        }

        public final int getPointNum() {
            return this.pointNum;
        }

        public final int getResourceId() {
            return this.resourceId;
        }

        @Nullable
        public final Drawable getTabViewBackground() {
            return this.tabViewBackground;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int iHashCode = Integer.hashCode(this.resourceId) * 31;
            String str = this.name;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            boolean z = this.isRedDot;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            return ((iHashCode2 + i) * 31) + Integer.hashCode(this.pointNum);
        }

        public final boolean isRedDot() {
            return this.isRedDot;
        }

        public final void setTabViewBackground(@Nullable Drawable drawable) {
            this.tabViewBackground = drawable;
        }

        @NotNull
        public String toString() {
            return "TabData(resourceId=" + this.resourceId + ", name=" + this.name + ", isRedDot=" + this.isRedDot + ", pointNum=" + this.pointNum + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeInt(this.resourceId);
            parcel.writeString(this.name);
            parcel.writeInt(this.isRedDot ? 1 : 0);
            parcel.writeInt(this.pointNum);
        }
    }

    @Parcelize
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0087\b\u0018\u0000 V2\u00020\u0001:\u0001WB=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JN\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00022\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J \u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b$\u0010%R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010\rR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b(\u0010\rR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b)\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0011R\"\u0010,\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0019\"\u0004\b/\u00100R\"\u00101\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u00100R\"\u00104\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010-\u001a\u0004\b5\u0010\u0019\"\u0004\b6\u00100R\"\u00107\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010\u0019\"\u0004\b9\u00100R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010A\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010-\u001a\u0004\bB\u0010\u0019\"\u0004\bC\u00100R\"\u0010D\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010-\u001a\u0004\bE\u0010\u0019\"\u0004\bF\u00100R\"\u0010G\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010-\u001a\u0004\bH\u0010\u0019\"\u0004\bI\u00100R\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010Q\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bQ\u0010S\"\u0004\bT\u0010U¨\u0006X"}, d2 = {"Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TableItemData;", "Landroid/os/Parcelable;", "", "Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TabData;", "tabNames", "listContent", "Landroid/content/Intent;", "layoutContent", "Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$ItemType;", "itemType", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$ItemType;)V", "component1", "()Ljava/util/List;", "component2", "component3", "component4", "()Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$ItemType;", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$ItemType;)Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TableItemData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/util/List;", "getTabNames", "getListContent", "getLayoutContent", "Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$ItemType;", "getItemType", "topPadding", "I", "getTopPadding", "setTopPadding", "(I)V", "leftPadding", "getLeftPadding", "setLeftPadding", "bottomPadding", "getBottomPadding", "setBottomPadding", "rightPadding", "getRightPadding", "setRightPadding", "Landroid/graphics/drawable/Drawable;", "tabLayoutBackground", "Landroid/graphics/drawable/Drawable;", "getTabLayoutBackground", "()Landroid/graphics/drawable/Drawable;", "setTabLayoutBackground", "(Landroid/graphics/drawable/Drawable;)V", "textNormalColor", "getTextNormalColor", "setTextNormalColor", "textSelectedColor", "getTextSelectedColor", "setTextSelectedColor", "selectedTabIndicatorColor", "getSelectedTabIndicatorColor", "setSelectedTabIndicatorColor", "", "textSize", UserInfo.SEX_FEMALE, "getTextSize", "()F", "setTextSize", "(F)V", "isAutoBold", "Z", "()Z", "setAutoBold", "(Z)V", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class TableItemData implements Parcelable {
        private int bottomPadding;
        private boolean isAutoBold;

        @NotNull
        private final ItemType itemType;

        @Nullable
        private final List<Intent> layoutContent;
        private int leftPadding;

        @Nullable
        private final List<TableItemData> listContent;
        private int rightPadding;
        private int selectedTabIndicatorColor;

        @Nullable
        private Drawable tabLayoutBackground;

        @NotNull
        private final List<TabData> tabNames;
        private int textNormalColor;
        private int textSelectedColor;
        private float textSize;
        private int topPadding;

        @NotNull
        public static final Parcelable.Creator<TableItemData> CREATOR = new b();

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class b implements Parcelable.Creator<TableItemData> {
            @Override // android.os.Parcelable.Creator
            @NotNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TableItemData createFromParcel(@NotNull Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(TabData.CREATOR.createFromParcel(parcel));
                }
                ArrayList arrayList3 = null;
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i3 = parcel.readInt();
                    arrayList = new ArrayList(i3);
                    for (int i4 = 0; i4 != i3; i4++) {
                        arrayList.add(TableItemData.CREATOR.createFromParcel(parcel));
                    }
                }
                if (parcel.readInt() != 0) {
                    int i5 = parcel.readInt();
                    arrayList3 = new ArrayList(i5);
                    for (int i6 = 0; i6 != i5; i6++) {
                        arrayList3.add(parcel.readParcelable(TableItemData.class.getClassLoader()));
                    }
                }
                return new TableItemData(arrayList2, arrayList, arrayList3, ItemType.valueOf(parcel.readString()));
            }

            @Override // android.os.Parcelable.Creator
            @NotNull
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TableItemData[] newArray(int i) {
                return new TableItemData[i];
            }
        }

        public TableItemData(@NotNull List<TabData> tabNames, @Nullable List<TableItemData> list, @Nullable List<Intent> list2, @NotNull ItemType itemType) {
            Intrinsics.checkNotNullParameter(tabNames, "tabNames");
            Intrinsics.checkNotNullParameter(itemType, "itemType");
            this.tabNames = tabNames;
            this.listContent = list;
            this.layoutContent = list2;
            this.itemType = itemType;
            this.textNormalColor = -1;
            this.textSelectedColor = -1;
            this.selectedTabIndicatorColor = -1;
            this.textSize = -1.0f;
            this.isAutoBold = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TableItemData copy$default(TableItemData tableItemData, List list, List list2, List list3, ItemType itemType, int i, Object obj) {
            if ((i & 1) != 0) {
                list = tableItemData.tabNames;
            }
            if ((i & 2) != 0) {
                list2 = tableItemData.listContent;
            }
            if ((i & 4) != 0) {
                list3 = tableItemData.layoutContent;
            }
            if ((i & 8) != 0) {
                itemType = tableItemData.itemType;
            }
            return tableItemData.copy(list, list2, list3, itemType);
        }

        @NotNull
        public final List<TabData> component1() {
            return this.tabNames;
        }

        @Nullable
        public final List<TableItemData> component2() {
            return this.listContent;
        }

        @Nullable
        public final List<Intent> component3() {
            return this.layoutContent;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final ItemType getItemType() {
            return this.itemType;
        }

        @NotNull
        public final TableItemData copy(@NotNull List<TabData> tabNames, @Nullable List<TableItemData> listContent, @Nullable List<Intent> layoutContent, @NotNull ItemType itemType) {
            Intrinsics.checkNotNullParameter(tabNames, "tabNames");
            Intrinsics.checkNotNullParameter(itemType, "itemType");
            return new TableItemData(tabNames, listContent, layoutContent, itemType);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TableItemData)) {
                return false;
            }
            TableItemData tableItemData = (TableItemData) other;
            return Intrinsics.areEqual(this.tabNames, tableItemData.tabNames) && Intrinsics.areEqual(this.listContent, tableItemData.listContent) && Intrinsics.areEqual(this.layoutContent, tableItemData.layoutContent) && this.itemType == tableItemData.itemType;
        }

        public final int getBottomPadding() {
            return this.bottomPadding;
        }

        @NotNull
        public final ItemType getItemType() {
            return this.itemType;
        }

        @Nullable
        public final List<Intent> getLayoutContent() {
            return this.layoutContent;
        }

        public final int getLeftPadding() {
            return this.leftPadding;
        }

        @Nullable
        public final List<TableItemData> getListContent() {
            return this.listContent;
        }

        public final int getRightPadding() {
            return this.rightPadding;
        }

        public final int getSelectedTabIndicatorColor() {
            return this.selectedTabIndicatorColor;
        }

        @Nullable
        public final Drawable getTabLayoutBackground() {
            return this.tabLayoutBackground;
        }

        @NotNull
        public final List<TabData> getTabNames() {
            return this.tabNames;
        }

        public final int getTextNormalColor() {
            return this.textNormalColor;
        }

        public final int getTextSelectedColor() {
            return this.textSelectedColor;
        }

        public final float getTextSize() {
            return this.textSize;
        }

        public final int getTopPadding() {
            return this.topPadding;
        }

        public int hashCode() {
            int iHashCode = this.tabNames.hashCode() * 31;
            List<TableItemData> list = this.listContent;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Intent> list2 = this.layoutContent;
            return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.itemType.hashCode();
        }

        /* renamed from: isAutoBold, reason: from getter */
        public final boolean getIsAutoBold() {
            return this.isAutoBold;
        }

        public final void setAutoBold(boolean z) {
            this.isAutoBold = z;
        }

        public final void setBottomPadding(int i) {
            this.bottomPadding = i;
        }

        public final void setLeftPadding(int i) {
            this.leftPadding = i;
        }

        public final void setRightPadding(int i) {
            this.rightPadding = i;
        }

        public final void setSelectedTabIndicatorColor(int i) {
            this.selectedTabIndicatorColor = i;
        }

        public final void setTabLayoutBackground(@Nullable Drawable drawable) {
            this.tabLayoutBackground = drawable;
        }

        public final void setTextNormalColor(int i) {
            this.textNormalColor = i;
        }

        public final void setTextSelectedColor(int i) {
            this.textSelectedColor = i;
        }

        public final void setTextSize(float f) {
            this.textSize = f;
        }

        public final void setTopPadding(int i) {
            this.topPadding = i;
        }

        @NotNull
        public String toString() {
            return "TableItemData(tabNames=" + this.tabNames + ", listContent=" + this.listContent + ", layoutContent=" + this.layoutContent + ", itemType=" + this.itemType + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            List<TabData> list = this.tabNames;
            parcel.writeInt(list.size());
            Iterator<TabData> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, flags);
            }
            List<TableItemData> list2 = this.listContent;
            if (list2 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list2.size());
                Iterator<TableItemData> it2 = list2.iterator();
                while (it2.hasNext()) {
                    it2.next().writeToParcel(parcel, flags);
                }
            }
            List<Intent> list3 = this.layoutContent;
            if (list3 == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list3.size());
                Iterator<Intent> it3 = list3.iterator();
                while (it3.hasNext()) {
                    parcel.writeParcelable(it3.next(), flags);
                }
            }
            parcel.writeString(this.itemType.name());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public COUIMultiTabAdapter(@NotNull Fragment fragment, @NotNull TableItemData tableItemData) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tableItemData, "tableItemData");
        this.tableItemData = tableItemData;
    }

    @Override // com.coui.appcompat.viewpager.adapter.COUIFragmentStateAdapter
    @NotNull
    public Fragment createFragment(int position) throws IllegalAccessException, InstantiationException {
        TableItemData tableItemData = this.tableItemData;
        Intrinsics.checkNotNull(tableItemData);
        if (tableItemData.getItemType().getValue() != ItemType.Content.getValue()) {
            COUITabLayoutFragment cOUITabLayoutFragment = new COUITabLayoutFragment();
            List<TableItemData> listContent = tableItemData.getListContent();
            Intrinsics.checkNotNull(listContent);
            cOUITabLayoutFragment.i0(listContent.get(position));
            return cOUITabLayoutFragment;
        }
        List<Intent> layoutContent = tableItemData.getLayoutContent();
        Intrinsics.checkNotNull(layoutContent);
        Intent intent = layoutContent.get(position);
        Object objNewInstance = Class.forName(intent.getAction()).newInstance();
        Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        Fragment fragment = (Fragment) objNewInstance;
        Bundle extras = intent.getExtras();
        if (extras != null) {
            fragment.setArguments(extras);
        }
        return fragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        TableItemData tableItemData = this.tableItemData;
        if (tableItemData == null) {
            return 0;
        }
        if (tableItemData.getItemType().getValue() == ItemType.Content.getValue()) {
            List<Intent> layoutContent = tableItemData.getLayoutContent();
            Intrinsics.checkNotNull(layoutContent);
            return layoutContent.size();
        }
        List<TableItemData> listContent = tableItemData.getListContent();
        Intrinsics.checkNotNull(listContent);
        return listContent.size();
    }
}
