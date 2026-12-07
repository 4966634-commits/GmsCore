package com.heytap.health.watch.music.transfer.manage;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.music.R$layout;
import com.heytap.health.watch.music.R$menu;
import com.heytap.health.watch.music.R$string;
import com.heytap.health.watch.music.transfer.manage.SimplePlaylistAdapter;
import com.oplus.aiunit.vision.b96;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.ov5;
import com.oplus.aiunit.vision.wmc;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ChoosePlaylistActivity extends BaseActivity implements SimplePlaylistAdapter.a, b96.b {
    public COUIRecyclerView i;
    public SimplePlaylistAdapter j;
    public String k;

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.i = (COUIRecyclerView) findViewById(com.heytap.health.watch.music.R$id.simple_playlist_rv);
        this.mToolbar.setTitle(getString(R$string.watch_music_add_to_playlist));
        this.mToolbar.setIsTitleCenterStyle(false);
        initToolbar(this.mToolbar, true);
        this.i.setLayoutManager(new LinearLayoutManager(this));
        SimplePlaylistAdapter simplePlaylistAdapter = new SimplePlaylistAdapter(this);
        this.j = simplePlaylistAdapter;
        this.i.setAdapter(simplePlaylistAdapter);
    }

    private void qa() {
        jnc.G(this.k).k.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.g63
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.ra((Map) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.b96.b
    public void W6(DialogInterface dialogInterface, String str) {
        if (ov5.b(this, this.k) && !TextUtils.isEmpty(str)) {
            if (this.j.u().contains(str)) {
                iin.e(getString(R$string.watch_music_playlist_name_duplicated));
                return;
            }
            jnc.G(this.k).R(str, jnc.G(this.k).i.getValue());
            iin.e(getString(R$string.watch_music_add_to, str));
            dialogInterface.dismiss();
            finish();
        }
    }

    @Override // com.heytap.health.watch.music.transfer.manage.SimplePlaylistAdapter.a
    public void d(String str) {
        if (ov5.b(this, this.k)) {
            List<wmc> value = jnc.G(this.k).i.getValue();
            if (value != null) {
                jnc.G(this.k).q(str, value);
            }
            iin.e(getString(R$string.watch_music_add_to, str));
            finish();
        }
    }

    @Override // com.heytap.health.watch.music.transfer.manage.SimplePlaylistAdapter.a
    public void e() throws Resources.NotFoundException {
        if (ov5.b(this, this.k)) {
            if (jnc.G(this.k).I() >= 19) {
                iin.e(getString(R$string.watch_music_playlist_size_overflow));
            } else {
                b96.d(this, getString(R$string.watch_music_new_playlist), "", getString(R$string.watch_music_input_playlist_name_hint), getString(R$string.watch_music_cancel), getString(R$string.watch_music_save), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.h63
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                }, this);
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.watch_music_choose_playlist_activity);
        this.k = oea.h(getIntent(), "currentMac");
        initView();
        qa();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.watch_music_edit_menu, menu);
        menu.findItem(com.heytap.health.watch.music.R$id.menu_cancel).setVisible(true);
        menu.findItem(com.heytap.health.watch.music.R$id.menu_edit).setVisible(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != com.heytap.health.watch.music.R$id.menu_cancel) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    public final /* synthetic */ void ra(Map map) {
        if (map == null) {
            return;
        }
        this.j.x(new ArrayList(map.keySet()));
    }
}
