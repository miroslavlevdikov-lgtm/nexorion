package gbcorp.c133.nexorion.pro.data.repository

import gbcorp.c133.nexorion.pro.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalTime

class NXORServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "Cloud Migration & Modernisation",
            description = "A structured end-to-end programme for migrating legacy workloads to cloud-native architectures. We assess, plan, and execute lift-and-shift, re-platform, and refactor strategies — ensuring continuity, performance, and full observability from day one.",
            category = "Cloud",
            price = 7200.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(14, 0), LocalTime.of(16, 0),
            ),
            imageUrl = "https://images.unsplash.com/photo-1504384308090-c894fdcc538d?w=800",
        ),
        ServiceModel(
            id = 2,
            name = "Cyber Resilience Assessment",
            description = "A comprehensive review of your organisation's security posture across identity, endpoints, networks, and applications. We deliver a prioritised remediation roadmap aligned to NIST CSF and ISO 27001, with actionable controls your teams can implement immediately.",
            category = "Security",
            price = 8500.00,
            availableTime = listOf(
                LocalTime.of(9, 30), LocalTime.of(11, 30),
                LocalTime.of(14, 0), LocalTime.of(15, 30),
            ),
            imageUrl = "https://images.unsplash.com/photo-1614064641938-3bbee52942c7?w=800",
        ),
        ServiceModel(
            id = 3,
            name = "Digital Transformation Roadmap",
            description = "We partner with executive and engineering leadership to define a pragmatic multi-year technology strategy. From capability mapping and technology selection to governance design and delivery sequencing — we build the roadmap your organisation can actually execute.",
            category = "Strategy",
            price = 10500.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(13, 0), LocalTime.of(15, 0),
            ),
            imageUrl = "https://images.unsplash.com/photo-1551288049-bebda4e38f71?w=800",
        ),
        ServiceModel(
            id = 4,
            name = "Enterprise Integration Architecture",
            description = "Design and implementation of scalable integration patterns — event-driven messaging, API gateways, and service mesh — that connect your enterprise systems without creating brittle point-to-point dependencies that stall future change programmes.",
            category = "Integration",
            price = 6800.00,
            availableTime = listOf(
                LocalTime.of(10, 0), LocalTime.of(12, 0),
                LocalTime.of(14, 30), LocalTime.of(16, 0),
            ),
            imageUrl = "https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=800",
        ),
        ServiceModel(
            id = 5,
            name = "Technology Leadership Advisory",
            description = "Embedded fractional CTO and technical advisory services for organisations building or scaling engineering functions. We work alongside your leadership team on hiring strategy, architecture decisions, vendor selection, and delivery governance.",
            category = "Advisory",
            price = 4900.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(14, 0), LocalTime.of(16, 30),
            ),
            imageUrl = "https://images.unsplash.com/photo-1460925895917-afdab827c52f?w=800",
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> {
        return flowOf(services)
    }

    fun observeById(id: Int): Flow<ServiceModel?> {
        val service = services.firstOrNull { service -> service.id == id }
        return flowOf(service)
    }

    fun getById(id: Int): ServiceModel? {
        return services.firstOrNull { service -> service.id == id }
    }
}
