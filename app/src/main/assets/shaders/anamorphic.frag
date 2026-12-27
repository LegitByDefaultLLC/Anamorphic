#version 300 es
precision mediump float;
in vec2 vUv;
uniform sampler2D uTex;
uniform int uMode; // 0=planar, 1=cylindrical, 2=conical
uniform float uStrength;
out vec4 fragColor;
void main() {
    vec2 uv = vUv;
    if (uMode == 1) {
        uv.x = clamp((uv.x - 0.5) * uStrength + 0.5, 0.0, 1.0);
    } else if (uMode == 2) {
        float r = length(uv - 0.5);
        uv = 0.5 + (uv - 0.5) * (1.0 + uStrength * r);
    }
    fragColor = texture(uTex, clamp(uv, 0.0, 1.0));
}
