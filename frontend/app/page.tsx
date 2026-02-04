export default function Home() {
  return (
    <main className="flex min-h-screen flex-col items-center justify-center p-24">
      <div className="z-10 max-w-5xl w-full items-center justify-between font-mono text-sm">
        <h1 className="text-4xl font-bold text-center mb-8">
          Welcome to ObraSmart
        </h1>
        <p className="text-center text-lg mb-4">
          User Management System
        </p>
        <div className="mt-8 text-center">
          <p className="text-sm text-gray-600">
            This application is connected to the backend API at /api
          </p>
          <p className="text-xs text-gray-500 mt-2">
            Speed Insights is enabled and tracking performance metrics
          </p>
        </div>
      </div>
    </main>
  );
}
