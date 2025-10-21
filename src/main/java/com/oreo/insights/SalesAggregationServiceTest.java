package com.tuapp.insights;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.ApplicationEventPublisher;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class SalesAggregationServiceTest {

    @Test
    void shouldPublishWeeklySummaryEventWhenGeneratingSummary() {
        // 🧱 Arrange
        ApplicationEventPublisher mockPublisher = mock(ApplicationEventPublisher.class);
        SalesAggregationService service = new SalesAggregationService(mockPublisher);

        // 🎬 Act
        service.generateWeeklySummary();

        // 🔍 Assert
        ArgumentCaptor<WeeklySummaryEvent> eventCaptor = ArgumentCaptor.forClass(WeeklySummaryEvent.class);
        verify(mockPublisher, times(1)).publishEvent(eventCaptor.capture());

        WeeklySummaryEvent capturedEvent = eventCaptor.getValue();

        assertThat(capturedEvent).isNotNull();
        assertThat(capturedEvent.getMessage()).contains("Resumen semanal");
    }
}

