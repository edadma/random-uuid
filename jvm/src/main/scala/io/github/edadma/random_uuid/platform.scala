package io.github.edadma.random_uuid

import java.util.UUID

val platform = "jvm"

def randomUUID: String = UUID.randomUUID.toString
