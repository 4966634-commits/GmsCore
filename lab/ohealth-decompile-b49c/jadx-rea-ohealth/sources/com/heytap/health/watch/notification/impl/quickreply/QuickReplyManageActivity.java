package com.heytap.health.watch.notification.impl.quickreply;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.material.navigation.NavigationBarView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.notification.impl.R$color;
import com.heytap.health.watch.notification.impl.R$id;
import com.heytap.health.watch.notification.impl.R$layout;
import com.heytap.health.watch.notification.impl.R$menu;
import com.heytap.health.watch.notification.impl.R$string;
import com.heytap.health.watch.notification.impl.quickreply.QuickReplyAdapter;
import com.heytap.health.watch.notification.impl.quickreply.QuickReplyManageActivity;
import com.oplus.aiunit.vision.iin;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/ntf/QuickReplyManageActivity")
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 j2\u00020\u00012\u00020\u0002:\u0001kB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J3\u0010 \u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00050\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J3\u0010$\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00050\u001bH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0005H\u0002¢\u0006\u0004\b*\u0010\u0004J\u001d\u0010-\u001a\u00020\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130+H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010/H\u0014¢\u0006\u0004\b1\u00102J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u0002052\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b8\u00107J\u0017\u0010:\u001a\u0002052\u0006\u0010\u0014\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0005H\u0016¢\u0006\u0004\b>\u0010\u0004J\u0017\u0010?\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b?\u0010\u0012J\u000f\u0010@\u001a\u00020\u0005H\u0016¢\u0006\u0004\b@\u0010\u0004J\u000f\u0010A\u001a\u00020\u0005H\u0017¢\u0006\u0004\bA\u0010\u0004R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010I\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010`\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010c\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010WR\u0018\u0010g\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010WR\u0018\u0010i\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010W¨\u0006l"}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyManageActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter$b;", "<init>", "()V", "", "Fa", "Ia", "Ga", "Da", "Ja", "Ba", "Ca", "Ya", "ab", "", "selectedCount", "Za", "(I)V", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;", "item", "position", "Qa", "(Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;I)V", "Oa", "Lcom/coui/appcompat/edittext/COUIInputView;", "inputView", "Lkotlin/Function1;", "", "onConfirm", "Landroid/content/DialogInterface;", "dialog", "za", "(Lcom/coui/appcompat/edittext/COUIInputView;Lkotlin/jvm/functions/Function1;Landroid/content/DialogInterface;)V", DBHealthReviewPlan.TITLE, "initialText", "Ta", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroid/widget/EditText;", "editText", "Aa", "(Landroid/widget/EditText;)V", "Ka", "", "selectedItems", "Na", "(Ljava/util/List;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "onPrepareOptionsMenu", "Landroid/view/MenuItem;", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "V5", "(ILcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;)V", "Y1", "onSelectionChanged", "t6", "onBackPressed", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyRepository;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyRepository;", "repository", "Lcom/heytap/health/watch/notification/impl/quickreply/c;", "j", "Lcom/heytap/health/watch/notification/impl/quickreply/c;", "syncManager", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter;", "k", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyAdapter;", "adapter", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/coui/appcompat/bottomnavigation/COUINavigationView;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/coui/appcompat/bottomnavigation/COUINavigationView;", "bottomNavigationView", "n", "Landroid/view/MenuItem;", "bottomDeleteMenuItem", "Landroid/graphics/drawable/Drawable;", "o", "Landroid/graphics/drawable/Drawable;", "bottomDeleteIcon", "Landroidx/recyclerview/widget/ItemTouchHelper;", TtmlNode.TAG_P, "Landroidx/recyclerview/widget/ItemTouchHelper;", "itemTouchHelper", "q", "Ljava/lang/String;", "deviceMac", "r", "menuQuickReplyCancel", CmcdData.STREAMING_FORMAT_SS, "menuQuickReplyEdit", "t", "menuQuickReplySelectAll", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickReplyManageActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickReplyManageActivity.kt\ncom/heytap/health/watch/notification/impl/quickreply/QuickReplyManageActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,420:1\n1563#2:421\n1634#2,3:422\n827#2:425\n855#2,2:426\n360#2,7:428\n*S KotlinDebug\n*F\n+ 1 QuickReplyManageActivity.kt\ncom/heytap/health/watch/notification/impl/quickreply/QuickReplyManageActivity\n*L\n397#1:421\n397#1:422,3\n398#1:425\n398#1:426,2\n262#1:428,7\n*E\n"})
/* loaded from: classes2.dex */
public final class QuickReplyManageActivity extends BaseActivity implements QuickReplyAdapter.b {

    /* renamed from: i, reason: from kotlin metadata */
    public QuickReplyRepository repository;

    /* renamed from: j, reason: from kotlin metadata */
    public c syncManager;

    /* renamed from: k, reason: from kotlin metadata */
    public QuickReplyAdapter adapter;

    /* renamed from: l, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: m, reason: from kotlin metadata */
    public COUINavigationView bottomNavigationView;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public MenuItem bottomDeleteMenuItem;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Drawable bottomDeleteIcon;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public ItemTouchHelper itemTouchHelper;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String deviceMac = "";

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public MenuItem menuQuickReplyCancel;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public MenuItem menuQuickReplyEdit;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public MenuItem menuQuickReplySelectAll;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/health/watch/notification/impl/quickreply/QuickReplyManageActivity$b", "Landroid/text/TextWatcher;", "", CmcdData.STREAMING_FORMAT_SS, "", TtmlNode.START, DataCollection.COUNT, TtmlNode.ANNOTATION_POSITION_AFTER, "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", TtmlNode.ANNOTATION_POSITION_BEFORE, "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements TextWatcher {
        public final /* synthetic */ COUIInputView i;
        public final /* synthetic */ QuickReplyManageActivity j;
        public final /* synthetic */ AlertDialog k;

        public b(COUIInputView cOUIInputView, QuickReplyManageActivity quickReplyManageActivity, AlertDialog alertDialog) {
            this.i = cOUIInputView;
            this.j = quickReplyManageActivity;
            this.k = alertDialog;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            int length = s != null ? s.length() : 0;
            if (length >= 30) {
                this.i.E(this.j.getString(R$string.notification_quick_reply_edit_max_length));
            } else {
                this.i.E("");
            }
            Button button = this.k.getButton(-1);
            if (button != null) {
                button.setEnabled(length > 0);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }
    }

    private final void Ba() {
        QuickReplyAdapter quickReplyAdapter = this.adapter;
        COUINavigationView cOUINavigationView = null;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        quickReplyAdapter.z();
        this.mToolbar.setIsTitleCenterStyle(true);
        this.mToolbar.setTitle(getString(R$string.notification_quick_reply_select_items));
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(false);
        }
        COUINavigationView cOUINavigationView2 = this.bottomNavigationView;
        if (cOUINavigationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigationView");
        } else {
            cOUINavigationView = cOUINavigationView2;
        }
        cOUINavigationView.setVisibility(0);
        Za(0);
        invalidateOptionsMenu();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    private final void Ca() {
        QuickReplyAdapter quickReplyAdapter = this.adapter;
        COUINavigationView cOUINavigationView = null;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        quickReplyAdapter.A();
        this.mToolbar.setIsTitleCenterStyle(false);
        this.mToolbar.setTitle(getString(com.heytap.health.watch.notification.R$string.settings_notification_quick_reply));
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        COUINavigationView cOUINavigationView2 = this.bottomNavigationView;
        if (cOUINavigationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigationView");
        } else {
            cOUINavigationView = cOUINavigationView2;
        }
        cOUINavigationView.setVisibility(8);
        invalidateOptionsMenu();
    }

    public static final boolean Ea(QuickReplyManageActivity quickReplyManageActivity, MenuItem item) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != R$id.quick_reply_bottom_delete || !item.isEnabled()) {
            return true;
        }
        quickReplyManageActivity.Ka();
        return true;
    }

    private final void Fa() {
        String stringExtra = getIntent().getStringExtra("currentMac");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.deviceMac = stringExtra;
        this.repository = new QuickReplyRepository(this.deviceMac);
        QuickReplyRepository quickReplyRepository = this.repository;
        if (quickReplyRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repository");
            quickReplyRepository = null;
        }
        this.syncManager = new c(quickReplyRepository);
    }

    private final void Ga() {
        View viewFindViewById = findViewById(R$id.rv_quick_reply);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        this.adapter = new QuickReplyAdapter(this, new Function1() { // from class: com.oplus.aiunit.vision.r7f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuickReplyManageActivity.Ha(this.i, ((Integer) obj).intValue());
            }
        });
        RecyclerView recyclerView = this.recyclerView;
        QuickReplyAdapter quickReplyAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        QuickReplyAdapter quickReplyAdapter2 = this.adapter;
        if (quickReplyAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter2 = null;
        }
        recyclerView2.setAdapter(quickReplyAdapter2);
        QuickReplyAdapter quickReplyAdapter3 = this.adapter;
        if (quickReplyAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter3 = null;
        }
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new QuickReplyItemTouchHelper(quickReplyAdapter3));
        this.itemTouchHelper = itemTouchHelper;
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        itemTouchHelper.attachToRecyclerView(recyclerView3);
        QuickReplyAdapter quickReplyAdapter4 = this.adapter;
        if (quickReplyAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            quickReplyAdapter = quickReplyAdapter4;
        }
        quickReplyAdapter.N(this.itemTouchHelper);
    }

    public static final String Ha(QuickReplyManageActivity quickReplyManageActivity, int i) {
        QuickReplyRepository quickReplyRepository = quickReplyManageActivity.repository;
        if (quickReplyRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repository");
            quickReplyRepository = null;
        }
        return quickReplyRepository.e(i);
    }

    private final void Ka() throws Resources.NotFoundException {
        QuickReplyAdapter quickReplyAdapter = this.adapter;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        final List<QuickReplyItem> listC = quickReplyAdapter.C();
        if (listC.isEmpty()) {
            return;
        }
        new COUIAlertDialogBuilder(this).setTitle(R$string.notification_quick_reply_delete_confirm_title).setPositiveButton(R$string.notification_quick_reply_delete, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.x7f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                QuickReplyManageActivity.La(this.i, listC, dialogInterface, i);
            }
        }).setNegativeButton(R$string.notification_quick_reply_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.y7f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                QuickReplyManageActivity.Ma(dialogInterface, i);
            }
        }).show();
    }

    public static final void La(QuickReplyManageActivity quickReplyManageActivity, List list, DialogInterface dialogInterface, int i) {
        quickReplyManageActivity.Na(list);
    }

    public static final void Ma(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final Unit Pa(QuickReplyManageActivity quickReplyManageActivity, String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        if (StringsKt.isBlank(newText)) {
            return Unit.INSTANCE;
        }
        QuickReplyItem quickReplyItem = new QuickReplyItem(System.currentTimeMillis(), 1, 0, newText, 4, null);
        QuickReplyAdapter quickReplyAdapter = quickReplyManageActivity.adapter;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        List<QuickReplyItem> mutableList = CollectionsKt.toMutableList((Collection) quickReplyAdapter.B());
        mutableList.add(quickReplyItem);
        QuickReplyRepository quickReplyRepository = quickReplyManageActivity.repository;
        if (quickReplyRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repository");
            quickReplyRepository = null;
        }
        quickReplyRepository.n(mutableList);
        QuickReplyAdapter quickReplyAdapter2 = quickReplyManageActivity.adapter;
        if (quickReplyAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter2 = null;
        }
        quickReplyAdapter2.P(mutableList);
        c cVar = quickReplyManageActivity.syncManager;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("syncManager");
            cVar = null;
        }
        c.c(cVar, quickReplyManageActivity.deviceMac, null, 2, null);
        return Unit.INSTANCE;
    }

    public static final String Ra(QuickReplyManageActivity quickReplyManageActivity, int i) {
        QuickReplyRepository quickReplyRepository = quickReplyManageActivity.repository;
        if (quickReplyRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repository");
            quickReplyRepository = null;
        }
        return quickReplyRepository.e(i);
    }

    public static final Unit Sa(String str, QuickReplyItem quickReplyItem, String str2, QuickReplyManageActivity quickReplyManageActivity, String newText) {
        QuickReplyItem quickReplyItem2;
        QuickReplyItem quickReplyItemCopy$default;
        Intrinsics.checkNotNullParameter(newText, "newText");
        if (Intrinsics.areEqual(newText, str)) {
            return Unit.INSTANCE;
        }
        if (quickReplyItem.getType() != 0 || Intrinsics.areEqual(newText, str2)) {
            quickReplyItem2 = quickReplyItem;
            quickReplyItemCopy$default = QuickReplyItem.copy$default(quickReplyItem2, 0L, 0, 0, newText, 7, null);
        } else {
            quickReplyItem2 = quickReplyItem;
            quickReplyItemCopy$default = QuickReplyItem.copy$default(quickReplyItem2, 0L, 1, 0, newText, 1, null);
        }
        QuickReplyAdapter quickReplyAdapter = quickReplyManageActivity.adapter;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        List<QuickReplyItem> mutableList = CollectionsKt.toMutableList((Collection) quickReplyAdapter.B());
        Iterator<QuickReplyItem> it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getId() == quickReplyItem2.getId()) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            mutableList.set(i, quickReplyItemCopy$default);
            QuickReplyRepository quickReplyRepository = quickReplyManageActivity.repository;
            if (quickReplyRepository == null) {
                Intrinsics.throwUninitializedPropertyAccessException("repository");
                quickReplyRepository = null;
            }
            quickReplyRepository.n(mutableList);
            QuickReplyAdapter quickReplyAdapter2 = quickReplyManageActivity.adapter;
            if (quickReplyAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                quickReplyAdapter2 = null;
            }
            quickReplyAdapter2.P(mutableList);
            c cVar = quickReplyManageActivity.syncManager;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncManager");
                cVar = null;
            }
            c.c(cVar, quickReplyManageActivity.deviceMac, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final boolean Ua(QuickReplyManageActivity quickReplyManageActivity, COUIInputView cOUIInputView, Function1 function1, AlertDialog alertDialog, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        Intrinsics.checkNotNull(cOUIInputView);
        quickReplyManageActivity.za(cOUIInputView, function1, alertDialog);
        return true;
    }

    public static final void Va(COUIInputView cOUIInputView, QuickReplyManageActivity quickReplyManageActivity) {
        cOUIInputView.getEditText().requestFocus();
        Object systemService = quickReplyManageActivity.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(cOUIInputView.getEditText(), 1);
    }

    public static final void Wa(QuickReplyManageActivity quickReplyManageActivity, COUIInputView cOUIInputView, Function1 function1, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNull(cOUIInputView);
        Intrinsics.checkNotNull(dialogInterface);
        quickReplyManageActivity.za(cOUIInputView, function1, dialogInterface);
    }

    public static final void Xa(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    private final void Ya() {
        QuickReplyAdapter quickReplyAdapter = this.adapter;
        QuickReplyAdapter quickReplyAdapter2 = null;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        if (quickReplyAdapter.D()) {
            QuickReplyAdapter quickReplyAdapter3 = this.adapter;
            if (quickReplyAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                quickReplyAdapter2 = quickReplyAdapter3;
            }
            quickReplyAdapter2.y();
        } else {
            QuickReplyAdapter quickReplyAdapter4 = this.adapter;
            if (quickReplyAdapter4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                quickReplyAdapter2 = quickReplyAdapter4;
            }
            quickReplyAdapter2.M();
        }
        ab();
    }

    public final void Aa(EditText editText) {
        editText.setSingleLine(false);
        editText.setInputType(131073);
        editText.setMaxLines(5);
        editText.setMinLines(1);
        editText.setGravity(8388659);
        editText.setVerticalScrollBarEnabled(true);
    }

    public final void Da() {
        Drawable drawableMutate;
        Drawable icon;
        View viewFindViewById = findViewById(R$id.bottom_navigation_delete);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUINavigationView cOUINavigationView = (COUINavigationView) viewFindViewById;
        this.bottomNavigationView = cOUINavigationView;
        COUINavigationView cOUINavigationView2 = null;
        if (cOUINavigationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigationView");
            cOUINavigationView = null;
        }
        MenuItem menuItemFindItem = cOUINavigationView.getMenu().findItem(R$id.quick_reply_bottom_delete);
        this.bottomDeleteMenuItem = menuItemFindItem;
        if (menuItemFindItem == null || (icon = menuItemFindItem.getIcon()) == null || (drawableMutate = icon.mutate()) == null) {
            drawableMutate = null;
        } else {
            MenuItem menuItem = this.bottomDeleteMenuItem;
            if (menuItem != null) {
                menuItem.setIcon(drawableMutate);
            }
        }
        this.bottomDeleteIcon = drawableMutate;
        COUINavigationView cOUINavigationView3 = this.bottomNavigationView;
        if (cOUINavigationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigationView");
        } else {
            cOUINavigationView2 = cOUINavigationView3;
        }
        cOUINavigationView2.setOnItemSelectedListener(new NavigationBarView.c() { // from class: com.oplus.aiunit.vision.t7f
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem2) {
                return QuickReplyManageActivity.Ea(this.i, menuItem2);
            }
        });
    }

    public final void Ia() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(com.heytap.health.watch.notification.R$string.settings_notification_quick_reply));
        this.mToolbar.setIsTitleCenterStyle(false);
        initToolbar(this.mToolbar, true);
    }

    public final void Ja() {
        QuickReplyRepository quickReplyRepository = this.repository;
        if (quickReplyRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repository");
            quickReplyRepository = null;
        }
        List<QuickReplyItem> listC = quickReplyRepository.c();
        QuickReplyAdapter quickReplyAdapter = this.adapter;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        quickReplyAdapter.P(listC);
        QuickReplyRepository quickReplyRepository2 = this.repository;
        if (quickReplyRepository2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repository");
            quickReplyRepository2 = null;
        }
        if (quickReplyRepository2.k()) {
            c cVar = this.syncManager;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncManager");
                cVar = null;
            }
            c.c(cVar, this.deviceMac, null, 2, null);
        }
    }

    public final void Na(List<QuickReplyItem> selectedItems) {
        List<QuickReplyItem> list = selectedItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((QuickReplyItem) it.next()).getId()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        QuickReplyAdapter quickReplyAdapter = this.adapter;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        List<QuickReplyItem> listB = quickReplyAdapter.B();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listB) {
            if (!set.contains(Long.valueOf(((QuickReplyItem) obj).getId()))) {
                arrayList2.add(obj);
            }
        }
        QuickReplyRepository quickReplyRepository = this.repository;
        if (quickReplyRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repository");
            quickReplyRepository = null;
        }
        quickReplyRepository.n(arrayList2);
        QuickReplyAdapter quickReplyAdapter2 = this.adapter;
        if (quickReplyAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter2 = null;
        }
        quickReplyAdapter2.P(arrayList2);
        c cVar = this.syncManager;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("syncManager");
            cVar = null;
        }
        c.c(cVar, this.deviceMac, null, 2, null);
        Ca();
    }

    public final void Oa() {
        String string = getString(R$string.notification_quick_reply_edit_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Ta(string, "", new Function1() { // from class: com.oplus.aiunit.vision.w7f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuickReplyManageActivity.Pa(this.i, (String) obj);
            }
        });
    }

    public final void Qa(final QuickReplyItem item, int position) {
        final String strSubstring;
        final String displayText = item.getDisplayText(new Function1() { // from class: com.oplus.aiunit.vision.u7f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuickReplyManageActivity.Ra(this.i, ((Integer) obj).intValue());
            }
        });
        if (displayText.length() > 30) {
            strSubstring = displayText.substring(0, 30);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = displayText;
        }
        String string = getString(R$string.notification_quick_reply_edit_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Ta(string, strSubstring, new Function1() { // from class: com.oplus.aiunit.vision.v7f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QuickReplyManageActivity.Sa(strSubstring, item, displayText, this, (String) obj);
            }
        });
    }

    public final void Ta(String title, String initialText, final Function1<? super String, Unit> onConfirm) {
        View viewInflate = getLayoutInflater().inflate(R$layout.dialog_quick_reply_edit, (ViewGroup) null);
        final COUIInputView cOUIInputView = (COUIInputView) viewInflate.findViewById(R$id.et_input);
        COUIEditText editText = cOUIInputView.getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
        Aa(editText);
        COUIEditText editText2 = cOUIInputView.getEditText();
        editText2.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(30)});
        editText2.setText(initialText);
        editText2.setSelection(initialText.length());
        final AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).setTitle(title).setView(viewInflate).setPositiveButton(R$string.notification_quick_reply_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.z7f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                QuickReplyManageActivity.Wa(this.i, cOUIInputView, onConfirm, dialogInterface, i);
            }
        }).setNegativeButton(R$string.notification_quick_reply_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.a8f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                QuickReplyManageActivity.Xa(dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        cOUIInputView.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.oplus.aiunit.vision.b8f
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return QuickReplyManageActivity.Ua(this.i, cOUIInputView, onConfirm, alertDialogCreate, textView, i, keyEvent);
            }
        });
        cOUIInputView.getEditText().addTextChangedListener(new b(cOUIInputView, this, alertDialogCreate));
        alertDialogCreate.show();
        COUIEditText editText3 = cOUIInputView.getEditText();
        Intrinsics.checkNotNullExpressionValue(editText3, "getEditText(...)");
        Aa(editText3);
        Button button = alertDialogCreate.getButton(-1);
        if (button != null) {
            button.setEnabled(initialText.length() > 0);
        }
        cOUIInputView.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.s7f
            @Override // java.lang.Runnable
            public final void run() {
                QuickReplyManageActivity.Va(cOUIInputView, this);
            }
        }, 200L);
    }

    @Override // com.heytap.health.watch.notification.impl.quickreply.QuickReplyAdapter.b
    public void V5(int position, @NotNull QuickReplyItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Qa(item, position);
    }

    @Override // com.heytap.health.watch.notification.impl.quickreply.QuickReplyAdapter.b
    public void Y1() {
        QuickReplyAdapter quickReplyAdapter = this.adapter;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        if (quickReplyAdapter.B().size() >= 15) {
            iin.e(getString(R$string.notification_quick_reply_max_count_toast, 15));
        } else {
            Oa();
        }
    }

    public final void Za(int selectedCount) {
        boolean z = selectedCount > 0;
        MenuItem menuItem = this.bottomDeleteMenuItem;
        if (menuItem != null) {
            menuItem.setEnabled(z);
        }
        Drawable drawable = this.bottomDeleteIcon;
        if (drawable == null) {
            return;
        }
        DrawableCompat.setTint(drawable, getColor(z ? R$color.notification_quick_reply_delete_enabled : R$color.notification_quick_reply_delete_disabled));
        MenuItem menuItem2 = this.bottomDeleteMenuItem;
        if (menuItem2 != null) {
            menuItem2.setIcon(drawable);
        }
    }

    public final void ab() {
        MenuItem menuItem = this.menuQuickReplySelectAll;
        if (menuItem != null) {
            QuickReplyAdapter quickReplyAdapter = this.adapter;
            if (quickReplyAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                quickReplyAdapter = null;
            }
            menuItem.setTitle(quickReplyAdapter.D() ? getString(R$string.notification_quick_reply_deselect_all) : getString(R$string.notification_quick_reply_select_all));
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        QuickReplyAdapter quickReplyAdapter = this.adapter;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        if (quickReplyAdapter.getIsEditMode()) {
            Ca();
        } else {
            finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_quick_reply_manage);
        Fa();
        Ia();
        Ga();
        Da();
        Ja();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R$menu.menu_quick_reply_toolbar, menu);
        this.menuQuickReplyCancel = menu.findItem(R$id.menu_quick_reply_cancel);
        this.menuQuickReplyEdit = menu.findItem(R$id.menu_quick_reply_edit);
        this.menuQuickReplySelectAll = menu.findItem(R$id.menu_quick_reply_select_all);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            finish();
            return true;
        }
        if (itemId == R$id.menu_quick_reply_cancel) {
            Ca();
            return true;
        }
        if (itemId == R$id.menu_quick_reply_edit) {
            Ba();
            return true;
        }
        if (itemId != R$id.menu_quick_reply_select_all) {
            return super.onOptionsItemSelected(item);
        }
        Ya();
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(@NotNull Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        QuickReplyAdapter quickReplyAdapter = this.adapter;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        if (quickReplyAdapter.getIsEditMode()) {
            MenuItem menuItem = this.menuQuickReplyEdit;
            if (menuItem != null) {
                menuItem.setVisible(false);
            }
            MenuItem menuItem2 = this.menuQuickReplyCancel;
            if (menuItem2 != null) {
                menuItem2.setVisible(true);
            }
            MenuItem menuItem3 = this.menuQuickReplySelectAll;
            if (menuItem3 != null) {
                menuItem3.setVisible(true);
            }
            ab();
        } else {
            MenuItem menuItem4 = this.menuQuickReplyEdit;
            if (menuItem4 != null) {
                menuItem4.setVisible(true);
            }
            MenuItem menuItem5 = this.menuQuickReplyCancel;
            if (menuItem5 != null) {
                menuItem5.setVisible(false);
            }
            MenuItem menuItem6 = this.menuQuickReplySelectAll;
            if (menuItem6 != null) {
                menuItem6.setVisible(false);
            }
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.heytap.health.watch.notification.impl.quickreply.QuickReplyAdapter.b
    public void onSelectionChanged(int selectedCount) {
        Za(selectedCount);
        ab();
    }

    @Override // com.heytap.health.watch.notification.impl.quickreply.QuickReplyAdapter.b
    public void t6() {
        QuickReplyAdapter quickReplyAdapter = this.adapter;
        if (quickReplyAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            quickReplyAdapter = null;
        }
        List<QuickReplyItem> listB = quickReplyAdapter.B();
        QuickReplyRepository quickReplyRepository = this.repository;
        if (quickReplyRepository == null) {
            Intrinsics.throwUninitializedPropertyAccessException("repository");
            quickReplyRepository = null;
        }
        quickReplyRepository.n(listB);
        c cVar = this.syncManager;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("syncManager");
            cVar = null;
        }
        c.c(cVar, this.deviceMac, null, 2, null);
    }

    public final void za(COUIInputView inputView, Function1<? super String, Unit> onConfirm, DialogInterface dialog) {
        String string = StringsKt.trim((CharSequence) String.valueOf(inputView.getEditText().getText())).toString();
        if (string.length() > 0) {
            onConfirm.invoke(string);
            dialog.dismiss();
        }
    }
}
