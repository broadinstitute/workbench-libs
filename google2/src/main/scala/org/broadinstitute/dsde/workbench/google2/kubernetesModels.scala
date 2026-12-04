package org.broadinstitute.dsde.workbench.google2

import org.broadinstitute.dsde.workbench.model.WorkbenchException

/** Common Kubernetes models */
final case class KubernetesInvalidNameException(message: String) extends WorkbenchException {
  override def getMessage: String = message
}

object KubernetesName {
  def withValidation[A](str: String, apply: String => A): Either[Throwable, A] = {
    val regex =
      "(?:[a-z](?:[-a-z0-9]{0,38}[a-z0-9])?)".r // this is taken directly from the google error message if you have an invalid nodepool name. Its not in the docs anywhere
    val isValidName: Boolean = regex.pattern.matcher(str).matches()

    if (isValidName) {
      Right(apply(str))
    } else {
      Left(
        KubernetesInvalidNameException(
          s"Kubernetes names must adhere to the following regex: $regex, you passed: $str."
        )
      )
    }
  }
}

sealed trait KubernetesSerializableName {
  def value: String
}

object KubernetesSerializableName {
  final case class NamespaceName(value: String) extends KubernetesSerializableName
  final case class ServiceAccountName(value: String) extends KubernetesSerializableName
  final case class ServiceName(value: String) extends KubernetesSerializableName
}
