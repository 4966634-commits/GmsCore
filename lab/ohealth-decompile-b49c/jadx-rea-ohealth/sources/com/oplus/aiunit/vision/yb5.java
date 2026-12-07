package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.SoundPool;
import androidx.media3.common.MimeTypes;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class yb5 implements ma0 {
    public final SoundPool i;
    public final AudioManager j;
    public final List<dc0> k = new ArrayList();

    public yb5(Context context, ja0 ja0Var) {
        this.i = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).setMaxStreams(ja0Var.p).build();
        this.j = (AudioManager) context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        if (context instanceof Activity) {
            ((Activity) context).setVolumeControlStream(3);
        }
    }

    @Override // com.oplus.aiunit.vision.jr0
    public rlc b(rm7 rm7Var) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        mb0 mb0Var = (mb0) rm7Var;
        MediaPlayer mediaPlayerM = m();
        if (mb0Var.t() != Files.FileType.Internal) {
            try {
                mediaPlayerM.setDataSource(mb0Var.e().getPath());
                mediaPlayerM.prepare();
                dc0 dc0Var = new dc0(this, mediaPlayerM);
                synchronized (this.k) {
                    this.k.add(dc0Var);
                }
                return dc0Var;
            } catch (Exception e) {
                throw new GdxRuntimeException("Error loading audio file: " + rm7Var, e);
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorU = mb0Var.u();
            mediaPlayerM.setDataSource(assetFileDescriptorU.getFileDescriptor(), assetFileDescriptorU.getStartOffset(), assetFileDescriptorU.getLength());
            assetFileDescriptorU.close();
            mediaPlayerM.prepare();
            dc0 dc0Var2 = new dc0(this, mediaPlayerM);
            synchronized (this.k) {
                this.k.add(dc0Var2);
            }
            return dc0Var2;
        } catch (Exception e2) {
            throw new GdxRuntimeException("Error loading audio file: " + rm7Var + "\nNote: Internal audio files must be placed in the assets directory.", e2);
        }
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() {
        synchronized (this.k) {
            try {
                Iterator it = new ArrayList(this.k).iterator();
                while (it.hasNext()) {
                    ((dc0) it.next()).dispose();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i.release();
    }

    @Override // com.oplus.aiunit.vision.ma0
    public void g(dc0 dc0Var) {
        synchronized (this.k) {
            this.k.remove(this);
        }
    }

    @Override // com.oplus.aiunit.vision.jr0
    public utj h(rm7 rm7Var) throws IOException {
        mb0 mb0Var = (mb0) rm7Var;
        if (mb0Var.t() != Files.FileType.Internal) {
            try {
                SoundPool soundPool = this.i;
                return new pc0(soundPool, this.j, soundPool.load(mb0Var.e().getPath(), 1));
            } catch (Exception e) {
                throw new GdxRuntimeException("Error loading audio file: " + rm7Var, e);
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorU = mb0Var.u();
            SoundPool soundPool2 = this.i;
            pc0 pc0Var = new pc0(soundPool2, this.j, soundPool2.load(assetFileDescriptorU, 1));
            assetFileDescriptorU.close();
            return pc0Var;
        } catch (IOException e2) {
            throw new GdxRuntimeException("Error loading audio file: " + rm7Var + "\nNote: Internal audio files must be placed in the assets directory.", e2);
        }
    }

    public MediaPlayer m() throws IllegalArgumentException {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(14).build());
        return mediaPlayer;
    }

    @Override // com.oplus.aiunit.vision.ma0
    public void pause() {
        synchronized (this.k) {
            try {
                for (dc0 dc0Var : this.k) {
                    if (dc0Var.b()) {
                        dc0Var.pause();
                        dc0Var.l = true;
                    } else {
                        dc0Var.l = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i.autoPause();
    }

    @Override // com.oplus.aiunit.vision.ma0
    public void resume() {
        synchronized (this.k) {
            for (int i = 0; i < this.k.size(); i++) {
                try {
                    if (this.k.get(i).l) {
                        this.k.get(i).h();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.i.autoResume();
    }
}
