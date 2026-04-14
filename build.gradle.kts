// Top-level build file where you can add configuration options common to all sub-projects/modules.

plugins { 
    kotlin("android") version "1.5.31"
    kotlin("kapt") version "1.5.31"
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}