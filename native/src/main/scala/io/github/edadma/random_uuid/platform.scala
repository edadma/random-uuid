package io.github.edadma.random_uuid

import io.github.edadma.libuuid.generateRandomString

val platform = "native"

object Platform:
  def randomUUID: String = generateRandomString
