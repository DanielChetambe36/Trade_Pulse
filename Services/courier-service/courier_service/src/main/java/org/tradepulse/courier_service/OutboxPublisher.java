package src.main.java.org.tradepulse.courier_service;

@Component
@RequiredArgsConstructor
public class OutboxPublisher {

    private final OutboxEventRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void publishPendingEvents() {

        List<OutboxEvent> events =
                repository.findTop100ByStatusOrderByCreatedAtAsc(
                        OutboxStatus.PENDING);

        for (OutboxEvent event : events) {

            try {

                kafkaTemplate.send(
                        event.getEventType(),
                        event.getPayload()
                );

                event.setStatus(OutboxStatus.PUBLISHED);
                event.setPublishedAt(LocalDateTime.now());

            } catch (Exception ex) {

                event.setRetryCount(
                        event.getRetryCount() + 1);

                event.setErrorMessage(ex.getMessage());

                event.setStatus(OutboxStatus.FAILED);
            }
        }
    }
}