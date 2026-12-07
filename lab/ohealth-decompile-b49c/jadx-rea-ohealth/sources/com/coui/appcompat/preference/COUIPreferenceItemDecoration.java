package com.coui.appcompat.preference;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes9.dex */
public class COUIPreferenceItemDecoration extends COUIRecyclerView.COUIDividerItemDecoration {
    public final int[] a;
    public final int[] b;
    public PreferenceScreen c;

    public COUIPreferenceItemDecoration(Context context, @NonNull PreferenceScreen preferenceScreen) {
        super(context);
        this.a = new int[2];
        this.b = new int[2];
        this.c = preferenceScreen;
    }

    public PreferenceScreen a() {
        return this.c;
    }

    public void b() {
        this.c = null;
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
    public int getDividerInsetEnd(RecyclerView recyclerView, int i) {
        int width;
        int width2;
        if (this.c == null) {
            return super.getDividerInsetEnd(recyclerView, i);
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof PreferenceGroupAdapter) {
            View childAt = recyclerView.getChildAt(i);
            Object item = ((PreferenceGroupAdapter) adapter).getItem(recyclerView.getChildAdapterPosition(childAt));
            if (item != null && (item instanceof COUIRecyclerView.ICOUIDividerDecorationInterface)) {
                boolean z = childAt.getLayoutDirection() == 1;
                COUIRecyclerView.ICOUIDividerDecorationInterface iCOUIDividerDecorationInterface = (COUIRecyclerView.ICOUIDividerDecorationInterface) item;
                View dividerEndAlignView = iCOUIDividerDecorationInterface.getDividerEndAlignView();
                if (dividerEndAlignView == null) {
                    return iCOUIDividerDecorationInterface.getDividerEndInset();
                }
                childAt.getLocationInWindow(this.a);
                dividerEndAlignView.getLocationInWindow(this.b);
                if (z) {
                    width = this.b[0] + dividerEndAlignView.getPaddingEnd();
                    width2 = this.a[0];
                } else {
                    width = this.a[0] + childAt.getWidth();
                    width2 = (this.b[0] + dividerEndAlignView.getWidth()) - dividerEndAlignView.getPaddingEnd();
                }
                return width - width2;
            }
        }
        return super.getDividerInsetStart(recyclerView, i);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
    public int getDividerInsetStart(RecyclerView recyclerView, int i) {
        int paddingStart;
        int width;
        if (this.c == null) {
            return super.getDividerInsetStart(recyclerView, i);
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof PreferenceGroupAdapter) {
            View childAt = recyclerView.getChildAt(i);
            Object item = ((PreferenceGroupAdapter) adapter).getItem(recyclerView.getChildAdapterPosition(childAt));
            if (item != null && (item instanceof COUIRecyclerView.ICOUIDividerDecorationInterface)) {
                boolean z = childAt.getLayoutDirection() == 1;
                COUIRecyclerView.ICOUIDividerDecorationInterface iCOUIDividerDecorationInterface = (COUIRecyclerView.ICOUIDividerDecorationInterface) item;
                View dividerStartAlignView = iCOUIDividerDecorationInterface.getDividerStartAlignView();
                if (dividerStartAlignView == null) {
                    return iCOUIDividerDecorationInterface.getDividerStartInset();
                }
                childAt.getLocationInWindow(this.a);
                dividerStartAlignView.getLocationInWindow(this.b);
                if (z) {
                    paddingStart = this.a[0] + childAt.getWidth();
                    width = (this.b[0] + dividerStartAlignView.getWidth()) - dividerStartAlignView.getPaddingStart();
                } else {
                    paddingStart = this.b[0] + dividerStartAlignView.getPaddingStart();
                    width = this.a[0];
                }
                return paddingStart - width;
            }
        }
        return super.getDividerInsetStart(recyclerView, i);
    }

    @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
    public boolean shouldDrawDivider(RecyclerView recyclerView, int i) {
        Object item;
        if (this.c == null) {
            return false;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if ((adapter instanceof PreferenceGroupAdapter) && (item = ((PreferenceGroupAdapter) adapter).getItem(recyclerView.getChildAdapterPosition(recyclerView.getChildAt(i)))) != null && (item instanceof COUIRecyclerView.ICOUIDividerDecorationInterface)) {
            return ((COUIRecyclerView.ICOUIDividerDecorationInterface) item).drawDivider();
        }
        return false;
    }
}
