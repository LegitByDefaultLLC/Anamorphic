package com.heptapod.anamorphic

import android.content.Context
import android.opengl.GLES30
import android.opengl.GLSurfaceView
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10

class AnamorphicRenderer(private val context: Context) : GLSurfaceView.Renderer {
    @Volatile var mode: Int = 0
    @Volatile var strength: Float = 1.0f

    private var programId: Int = 0

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES30.glClearColor(0.08f, 0.08f, 0.1f, 1.0f)
        val vertSrc = loadAsset("shaders/anamorphic.vert")
        val fragSrc = loadAsset("shaders/anamorphic.frag")
        programId = buildProgram(vertSrc, fragSrc)
    }

    override fun onSurfaceChanged(gl: GL10?, width: Int, height: Int) {
        GLES30.glViewport(0, 0, width, height)
    }

    override fun onDrawFrame(gl: GL10?) {
        GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT)
        if (programId != 0) {
            GLES30.glUseProgram(programId)
            val modeLoc = GLES30.glGetUniformLocation(programId, "uMode")
            val strengthLoc = GLES30.glGetUniformLocation(programId, "uStrength")
            GLES30.glUniform1i(modeLoc, mode)
            GLES30.glUniform1f(strengthLoc, strength)
        }
    }

    private fun loadAsset(path: String): String =
        context.assets.open(path).bufferedReader().use { it.readText() }

    private fun compileShader(type: Int, src: String): Int {
        val shader = GLES30.glCreateShader(type)
        GLES30.glShaderSource(shader, src)
        GLES30.glCompileShader(shader)
        return shader
    }

    private fun buildProgram(vertSrc: String, fragSrc: String): Int {
        val vs = compileShader(GLES30.GL_VERTEX_SHADER, vertSrc)
        val fs = compileShader(GLES30.GL_FRAGMENT_SHADER, fragSrc)
        val prog = GLES30.glCreateProgram()
        GLES30.glAttachShader(prog, vs)
        GLES30.glAttachShader(prog, fs)
        GLES30.glLinkProgram(prog)
        return prog
    }
}
