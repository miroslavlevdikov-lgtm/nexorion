package gbcorp.c133.nexorion.pro.data.repository

import gbcorp.c133.nexorion.pro.R
import gbcorp.c133.nexorion.pro.data.model.ServiceModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import java.time.LocalTime

class NXORServiceRepository {
    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "IT Strategy & Digital Transformation",
            description = "Comprehensive roadmap for modernizing your business technology stack. We assess current infrastructure, identify gaps, and create actionable digital transformation plans that align with your strategic objectives and drive measurable business outcomes.",
            category = "Strategy",
            price = 5000.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(14, 0), LocalTime.of(16, 0),
            ),
            imageRes = R.drawable.img_strategy,
        ),
        ServiceModel(
            id = 2,
            name = "Cybersecurity Audit & Assessment",
            description = "Thorough evaluation of your security posture. We identify vulnerabilities, assess risks, and deliver detailed reports with remediation strategies to protect your organization against evolving cyber threats.",
            category = "Security",
            price = 3500.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(10, 30),
                LocalTime.of(13, 0), LocalTime.of(15, 0),
            ),
            imageRes = R.drawable.img_cybersecurity,
        ),
        ServiceModel(
            id = 3,
            name = "Cloud Migration Services",
            description = "Seamless migration of your on-premises infrastructure to cloud platforms. We handle planning, execution, and post-migration optimization to ensure minimal downtime and maximum performance gains.",
            category = "Cloud",
            price = 8000.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(14, 0), LocalTime.of(16, 0),
            ),
            imageRes = R.drawable.img_cloud,
        ),
        ServiceModel(
            id = 4,
            name = "Business Process Optimization",
            description = "Streamline operations with data-driven process analysis. We identify bottlenecks, eliminate inefficiencies, and implement automation solutions that reduce costs and accelerate delivery timelines.",
            category = "Optimization",
            price = 4500.00,
            availableTime = listOf(
                LocalTime.of(10, 0), LocalTime.of(12, 0),
                LocalTime.of(14, 0), LocalTime.of(16, 0),
            ),
            imageRes = R.drawable.img_optimization,
        ),
        ServiceModel(
            id = 5,
            name = "Enterprise Software Integration",
            description = "Connect disparate systems with modern integration architectures. API design, middleware solutions, and data synchronization to create a unified technology ecosystem across your organization.",
            category = "Integration",
            price = 7000.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(13, 30), LocalTime.of(15, 30),
            ),
            imageRes = R.drawable.img_integration,
        ),
        ServiceModel(
            id = 6,
            name = "Data Analytics & Business Intelligence",
            description = "Transform raw data into actionable insights. We design dashboards, implement analytics pipelines, and train your team to make data-driven decisions that propel business growth.",
            category = "Analytics",
            price = 6000.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(14, 0), LocalTime.of(16, 0),
            ),
            imageRes = R.drawable.img_analytics,
        ),
        ServiceModel(
            id = 7,
            name = "IT Infrastructure Management",
            description = "Proactive monitoring, maintenance, and optimization of your IT environment. 24/7 support and rapid incident response to keep your critical systems running at peak performance.",
            category = "Infrastructure",
            price = 3000.00,
            availableTime = listOf(
                LocalTime.of(8, 0), LocalTime.of(10, 0),
                LocalTime.of(13, 0), LocalTime.of(15, 0),
                LocalTime.of(17, 0),
            ),
            imageRes = R.drawable.img_server_room,
        ),
        ServiceModel(
            id = 8,
            name = "Compliance & Governance",
            description = "Navigate regulatory requirements with confidence. GDPR, ISO 27001, SOC 2 compliance consulting and implementation to ensure your business meets all industry standards and legal obligations.",
            category = "Compliance",
            price = 4000.00,
            availableTime = listOf(
                LocalTime.of(9, 0), LocalTime.of(11, 0),
                LocalTime.of(14, 0), LocalTime.of(16, 0),
            ),
            imageRes = R.drawable.img_compliance,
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
