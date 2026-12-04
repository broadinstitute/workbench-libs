package org.broadinstitute.dsde.workbench.azure

import com.azure.messaging.servicebus.ServiceBusReceivedMessage
import org.broadinstitute.dsde.workbench.model.TraceId

object ServiceBusMessageUtils {

  def getTraceIdFromCorrelationId(message: ServiceBusReceivedMessage): Option[TraceId] =
    Option(message.getCorrelationId).map(new TraceId(_))
}
