package com.heytap.sporthealth.blib.helper;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.preference.COUIJumpPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.coui.appcompat.preference.COUISwitchPreference;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/a;", "", "<init>", "()V", "c", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/heytap/sporthealth/blib/helper/a$a;", "Lcom/heytap/sporthealth/blib/helper/a$b;", "Lcom/heytap/sporthealth/blib/helper/a$c;", "Lcom/heytap/sporthealth/blib/helper/a$d;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class a {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BP\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R*\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017R%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/a$a;", "Lcom/heytap/sporthealth/blib/helper/a;", "", DBHealthReviewPlan.TITLE, "iconRes", "Lkotlin/Function1;", "Lcom/coui/appcompat/preference/COUIJumpPreference;", "", "Lkotlin/ExtensionFunctionType;", DataCollection.CONTENT, "Landroid/view/View;", "onClick", "<init>", "(ILjava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "()I", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sporthealth.blib.helper.a$a, reason: collision with other inner class name */
    public static final class C0469a extends a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int title;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final Integer iconRes;

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final Function1<COUIJumpPreference, Unit> content;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final Function1<View, Unit> onClick;

        public /* synthetic */ C0469a(int i, Integer num, Function1 function1, Function1 function12, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : function1, (i2 & 8) != 0 ? null : function12);
        }

        @Nullable
        public final Function1<COUIJumpPreference, Unit> a() {
            return this.content;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Integer getIconRes() {
            return this.iconRes;
        }

        @Nullable
        public final Function1<View, Unit> c() {
            return this.onClick;
        }

        /* renamed from: d, reason: from getter */
        public final int getTitle() {
            return this.title;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C0469a(int i, @Nullable Integer num, @Nullable Function1<? super COUIJumpPreference, Unit> function1, @Nullable Function1<? super View, Unit> function12) {
            super(null);
            this.title = i;
            this.iconRes = num;
            this.content = function1;
            this.onClick = function12;
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R%\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/a$b;", "Lcom/heytap/sporthealth/blib/helper/a;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", TtmlNode.TAG_LAYOUT, "Lkotlin/Function1;", "Lcom/coui/appcompat/preference/COUIPreferenceCategory;", "", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "onClick", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int layout;

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final Function1<COUIPreferenceCategory, Unit> onClick;

        /* renamed from: a, reason: from getter */
        public final int getLayout() {
            return this.layout;
        }

        @Nullable
        public final Function1<COUIPreferenceCategory, Unit> b() {
            return this.onClick;
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BR\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001b\b\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t\u0012\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R*\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019R+\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/a$c;", "Lcom/heytap/sporthealth/blib/helper/a;", "", DBHealthReviewPlan.TITLE, "", "key", "Lkotlin/Function1;", "Lcom/coui/appcompat/preference/COUISwitchPreference;", "", "Lkotlin/ExtensionFunctionType;", DataCollection.CONTENT, "Lkotlin/Function2;", "", "onCheckChange", "<init>", "(ILjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "()I", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int title;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String key;

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final Function1<COUISwitchPreference, Unit> content;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final Function2<COUISwitchPreference, Boolean, Unit> onCheckChange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(int i, @NotNull String key, @Nullable Function1<? super COUISwitchPreference, Unit> function1, @Nullable Function2<? super COUISwitchPreference, ? super Boolean, Unit> function2) {
            super(null);
            Intrinsics.checkNotNullParameter(key, "key");
            this.title = i;
            this.key = key;
            this.content = function1;
            this.onCheckChange = function2;
        }

        @Nullable
        public final Function1<COUISwitchPreference, Unit> a() {
            return this.content;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final Function2<COUISwitchPreference, Boolean, Unit> c() {
            return this.onCheckChange;
        }

        /* renamed from: d, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR*\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0003\u0010\u0013R+\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/a$d;", "Lcom/heytap/sporthealth/blib/helper/a;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "()I", DBHealthReviewPlan.TITLE, "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "key", "Lkotlin/Function1;", "Lcom/coui/appcompat/preference/COUISwitchLoadingPreference;", "", "Lkotlin/ExtensionFunctionType;", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", DataCollection.CONTENT, "Lkotlin/Function2;", "", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "onCheckChange", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends a {

        /* renamed from: a, reason: from kotlin metadata */
        public final int title;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String key;

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public final Function1<COUISwitchLoadingPreference, Unit> content;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final Function2<COUISwitchLoadingPreference, Boolean, Unit> onCheckChange;

        @Nullable
        public final Function1<COUISwitchLoadingPreference, Unit> a() {
            return this.content;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final Function2<COUISwitchLoadingPreference, Boolean, Unit> c() {
            return this.onCheckChange;
        }

        /* renamed from: d, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public a() {
    }
}
