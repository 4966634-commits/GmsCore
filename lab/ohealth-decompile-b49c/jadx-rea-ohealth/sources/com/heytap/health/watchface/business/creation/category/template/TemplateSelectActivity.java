package com.heytap.health.watchface.business.creation.category.template;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.TemplateSelectActivity;
import com.heytap.health.watchface.business.creation.category.template.download.TemplateDebugDownloadActivity;
import com.oplus.aiunit.vision.hnp;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/main/TemplateSelectActivity")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0003\u001d\u001e\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "initToolbar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "ra", "pa", "", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$b;", "sa", "()Ljava/util/List;", "", "result", "qa", "(Ljava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/recyclerview/widget/RecyclerView;", "rvTemplateList", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$TemplateOptionAdapter;", "j", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$TemplateOptionAdapter;", "optionAdapter", "k", "b", "TemplateOptionAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateSelectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateSelectActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,151:1\n1669#2,8:152\n1869#2:165\n1869#2,2:170\n1870#2:172\n1#3:160\n18#4:161\n18#4:166\n3829#5:162\n4344#5,2:163\n3829#5:167\n4344#5,2:168\n*S KotlinDebug\n*F\n+ 1 TemplateSelectActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity\n*L\n67#1:152,8\n75#1:165\n80#1:170,2\n75#1:172\n72#1:161\n77#1:166\n74#1:162\n74#1:163,2\n79#1:167\n79#1:168,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateSelectActivity extends BaseActivity {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    public RecyclerView rvTemplateList;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final TemplateOptionAdapter optionAdapter = new TemplateOptionAdapter(new Function1() { // from class: com.oplus.aiunit.vision.e0n
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return TemplateSelectActivity.ta(this.i, (TemplateSelectActivity.TemplateOption) obj);
        }
    });

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$TemplateOptionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$TemplateOptionAdapter$OptionViewHolder;", "Lkotlin/Function1;", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$b;", "", "onClick", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", "list", "submitList", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$TemplateOptionAdapter$OptionViewHolder;", "getItemCount", "()I", "holder", "position", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$TemplateOptionAdapter$OptionViewHolder;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "", "j", "Ljava/util/List;", "data", "OptionViewHolder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class TemplateOptionAdapter extends RecyclerView.Adapter<OptionViewHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Function1<TemplateOption, Unit> onClick;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final List<TemplateOption> data;

        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$TemplateOptionAdapter$OptionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "Lkotlin/Function1;", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$b;", "", "onClick", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "option", "I", "(Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$b;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function1;", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "tvName", "k", "Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$b;", "current", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class OptionViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final Function1<TemplateOption, Unit> onClick;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final TextView tvName;

            /* renamed from: k, reason: from kotlin metadata */
            @Nullable
            public TemplateOption current;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public OptionViewHolder(@NotNull View itemView, @NotNull Function1<? super TemplateOption, Unit> onClick) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                this.onClick = onClick;
                View viewFindViewById = itemView.findViewById(R$id.tv_template_option_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.tvName = (TextView) viewFindViewById;
                itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.f0n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TemplateSelectActivity.TemplateOptionAdapter.OptionViewHolder.H(this.i, view);
                    }
                });
            }

            public static final void H(OptionViewHolder optionViewHolder, View view) {
                TemplateOption templateOption = optionViewHolder.current;
                if (templateOption != null) {
                    optionViewHolder.onClick.invoke(templateOption);
                }
            }

            public final void I(@NotNull TemplateOption option) {
                Intrinsics.checkNotNullParameter(option, "option");
                this.current = option;
                this.tvName.setText(option.getDisplayName());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public TemplateOptionAdapter(@NotNull Function1<? super TemplateOption, Unit> onClick) {
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            this.onClick = onClick;
            this.data = new ArrayList();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.data.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull OptionViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.I(this.data.get(position));
        }

        public final void submitList(@NotNull List<TemplateOption> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.data.clear();
            this.data.addAll(list);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public OptionViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_template_option, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            return new OptionViewHolder(viewInflate, this.onClick);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity$b;", "", "", "templateDirName", "configFileName", "displayName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.TemplateSelectActivity$b, reason: from toString */
    public static final /* data */ class TemplateOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String templateDirName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String configFileName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String displayName;

        public TemplateOption(@NotNull String templateDirName, @NotNull String configFileName, @NotNull String displayName) {
            Intrinsics.checkNotNullParameter(templateDirName, "templateDirName");
            Intrinsics.checkNotNullParameter(configFileName, "configFileName");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            this.templateDirName = templateDirName;
            this.configFileName = configFileName;
            this.displayName = displayName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getConfigFileName() {
            return this.configFileName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTemplateDirName() {
            return this.templateDirName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TemplateOption)) {
                return false;
            }
            TemplateOption templateOption = (TemplateOption) other;
            return Intrinsics.areEqual(this.templateDirName, templateOption.templateDirName) && Intrinsics.areEqual(this.configFileName, templateOption.configFileName) && Intrinsics.areEqual(this.displayName, templateOption.displayName);
        }

        public int hashCode() {
            return (((this.templateDirName.hashCode() * 31) + this.configFileName.hashCode()) * 31) + this.displayName.hashCode();
        }

        @NotNull
        public String toString() {
            return "TemplateOption(templateDirName=" + this.templateDirName + ", configFileName=" + this.configFileName + ", displayName=" + this.displayName + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TemplateSelectActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity\n*L\n1#1,328:1\n68#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(((TemplateOption) t).getTemplateDirName(), ((TemplateOption) t2).getTemplateDirName());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 TemplateSelectActivity.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateSelectActivity\n*L\n1#1,328:1\n68#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        public final /* synthetic */ Comparator i;

        public d(Comparator comparator) {
            this.i = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.i.compare(t, t2);
            return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((TemplateOption) t).getConfigFileName(), ((TemplateOption) t2).getConfigFileName());
        }
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        cOUIToolbar.setTitle(getString(R$string.watch_face_template_select_title));
        initToolbar(this, cOUIToolbar, true);
    }

    public static final Unit ta(TemplateSelectActivity templateSelectActivity, TemplateOption option) {
        Intrinsics.checkNotNullParameter(option, "option");
        templateSelectActivity.startActivity(new Intent(templateSelectActivity, (Class<?>) TemplateDebugDownloadActivity.class).putExtra("extra_template_dir", option.getTemplateDirName()).putExtra("extra_template_config_file", option.getConfigFileName()));
        templateSelectActivity.finish();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.watch_face_activity_template_select);
        initToolbar();
        ra();
        pa();
    }

    public final void pa() {
        this.optionAdapter.submitList(sa());
    }

    public final void qa(List<TemplateOption> result) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            String[] list = getAssets().list("template_demo");
            if (list == null) {
                list = new String[0];
            }
            objM4889constructorimpl = Result.m4889constructorimpl(list);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        String[] strArr = new String[0];
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = strArr;
        }
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : (Object[]) objM4889constructorimpl) {
            String str = (String) obj;
            Intrinsics.checkNotNull(str);
            if (StringsKt.startsWith$default(str, "creation_album_", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            String str3 = "template_demo/" + str2;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                String[] list2 = getAssets().list(str3);
                if (list2 == null) {
                    list2 = new String[0];
                }
                objM4889constructorimpl2 = Result.m4889constructorimpl(list2);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            String[] strArr2 = new String[0];
            if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
                objM4889constructorimpl2 = strArr2;
            }
            ArrayList<String> arrayList2 = new ArrayList();
            for (Object obj2 : (Object[]) objM4889constructorimpl2) {
                String str4 = (String) obj2;
                Intrinsics.checkNotNull(str4);
                if (StringsKt.startsWith$default(str4, "template", false, 2, (Object) null) && StringsKt.endsWith$default(str4, ".json", false, 2, (Object) null)) {
                    arrayList2.add(obj2);
                }
            }
            for (String str5 : arrayList2) {
                Intrinsics.checkNotNull(str2);
                Intrinsics.checkNotNull(str5);
                result.add(new TemplateOption(str2, str5, String.valueOf(str2)));
            }
        }
    }

    public final void ra() {
        View viewFindViewById = findViewById(R$id.rv_template_options);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.rvTemplateList = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTemplateList");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView2 = this.rvTemplateList;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTemplateList");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(this.optionAdapter);
        RecyclerView recyclerView3 = this.rvTemplateList;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvTemplateList");
            recyclerView3 = null;
        }
        recyclerView3.setItemAnimator(null);
    }

    public final List<TemplateOption> sa() {
        ArrayList arrayList = new ArrayList();
        qa(arrayList);
        if (arrayList.isEmpty()) {
            hnp.g("TemplateSelectActivity", "no template config found in assets/template_demo");
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add(((TemplateOption) obj).getTemplateDirName())) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, new d(new c()));
    }
}
