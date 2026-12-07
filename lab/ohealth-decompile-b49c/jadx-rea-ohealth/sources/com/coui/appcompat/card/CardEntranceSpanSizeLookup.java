package com.coui.appcompat.card;

import android.annotation.SuppressLint;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroupAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0001\nB\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\b\u0010\tR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005¨\u0006\u0010"}, d2 = {"Lcom/coui/appcompat/card/CardEntranceSpanSizeLookup;", "Landroidx/recyclerview/widget/GridLayoutManager$SpanSizeLookup;", "Landroidx/preference/PreferenceGroupAdapter;", "adapter", "<init>", "(Landroidx/preference/PreferenceGroupAdapter;)V", "", "position", "getSpanSize", "(I)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/preference/PreferenceGroupAdapter;", "getAdapter", "()Landroidx/preference/PreferenceGroupAdapter;", "setAdapter", "b", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class CardEntranceSpanSizeLookup extends GridLayoutManager.SpanSizeLookup {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public PreferenceGroupAdapter adapter;

    /* JADX WARN: Multi-variable type inference failed */
    public CardEntranceSpanSizeLookup() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    @SuppressLint({"RestrictedApi"})
    public int getSpanSize(int position) {
        PreferenceGroupAdapter preferenceGroupAdapter = this.adapter;
        Preference item = preferenceGroupAdapter != null ? preferenceGroupAdapter.getItem(position) : null;
        if (!(item instanceof COUICardEntrancePreference)) {
            return 2;
        }
        int cardType = ((COUICardEntrancePreference) item).getCardType();
        return (cardType == 1 || cardType != 2) ? 1 : 2;
    }

    public /* synthetic */ CardEntranceSpanSizeLookup(PreferenceGroupAdapter preferenceGroupAdapter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : preferenceGroupAdapter);
    }

    public CardEntranceSpanSizeLookup(@Nullable PreferenceGroupAdapter preferenceGroupAdapter) {
        this.adapter = preferenceGroupAdapter;
    }
}
