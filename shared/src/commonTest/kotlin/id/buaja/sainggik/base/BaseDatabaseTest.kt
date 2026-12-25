package id.buaja.sainggik.base

import app.cash.sqldelight.db.SqlDriver
import id.buaja.sainggik.core.database.DatabaseDriverFactory
import id.buaja.sainggik.core.database.DatabaseFactory
import kotlin.test.AfterTest

/**
 * Init driver for each platform. Should *always* be called to setup test
 */
expect fun createDriver(): SqlDriver

class TestDatabaseDriverFactory(
    private val driverProvider: () -> SqlDriver = ::createDriver,
) : DatabaseDriverFactory {
    override fun createDriver(): SqlDriver {
        return driverProvider()
    }
}

open class BaseDatabaseTest {
    private val driver: SqlDriver by lazy {
        createDriver()
    }

    val database by lazy {
        DatabaseFactory.createDatabase(
            driverFactory = TestDatabaseDriverFactory(
                driverProvider = { driver },
            ),
        )
    }

    @AfterTest
    fun afterTest() {
        driver.close()
    }
}
