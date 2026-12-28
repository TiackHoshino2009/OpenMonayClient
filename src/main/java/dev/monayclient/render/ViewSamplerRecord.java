package dev.monayclient.render;

import dev.monayclient.render.gl.GlSampler;
import dev.monayclient.render.gl.TextureRecord;

record ViewSamplerRecord(TextureRecord view, GlSampler sampler) {
}
