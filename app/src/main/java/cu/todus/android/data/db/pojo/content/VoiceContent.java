package cu.todus.android.data.db.pojo.content;

import androidx.compose.runtime.Immutable;
import java.util.Objects;

/**
 * File content for a recorded voice note with its duration and waveform sample (attachment type 4).
 *
 * @obfuscated_class cu.todus.android.data.db.pojo.content.VoiceContent
 */
@Immutable
public final class VoiceContent extends FileContent {

    private final long duration;
    private final String waveSample;

    public VoiceContent(long size) {
        this(0L, "", "", "", size, "");
    }

    public VoiceContent(long duration, String waveSample, String path, String url, long size, String hash) {
        super("", path, url, size, hash, 4);
        this.duration = duration;
        this.waveSample = Objects.requireNonNull(waveSample, "waveSample");
    }

    public long getDuration() {
        return duration;
    }

    public String getWaveSample() {
        return waveSample;
    }

    public VoiceContent rebuild(long duration, String waveSample, String path, String url, long size, String hash) {
        Objects.requireNonNull(waveSample, "waveSample");
        Objects.requireNonNull(path, "path");
        Objects.requireNonNull(url, "url");
        Objects.requireNonNull(hash, "hash");
        return new VoiceContent(duration, waveSample, path, url, size, hash);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VoiceContent)
                && super.equals(other)
                && duration == ((VoiceContent) other).duration;
    }

    @Override
    public int hashCode() {
        return (super.hashCode() * 31) + Long.hashCode(duration);
    }
}
