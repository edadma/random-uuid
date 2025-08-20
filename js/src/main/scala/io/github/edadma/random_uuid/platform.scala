package io.github.edadma.random_uuid

import scala.scalajs.js
import js.Dynamic.{global => g}

val platform = "js"

private val crypto = g.require("crypto")

def randomUUID: String = crypto.randomUUID().asInstanceOf[String]
