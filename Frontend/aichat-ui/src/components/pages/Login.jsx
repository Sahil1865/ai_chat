export default function Login() {
  return (
    <div className="min-h-screen flex items-center justify-center bg-[url('https://images.unsplash.com/photo-1525182008055-f88b95ff7980')] bg-cover bg-center">
      <div className="backdrop-blur-lg bg-black/40 p-10 rounded-xl w-[380px] shadow-2xl border border-white/20">
        <h1 className="text-white text-3xl font-bold mb-6 text-center">
          Sign In
        </h1>

        <input
          type="email"
          placeholder="Email"
          className="w-full mb-4 px-4 py-3 rounded bg-white/10 text-white placeholder-gray-300 outline-none focus:ring-2 focus:ring-red-600"
        />

        <input
          type="password"
          placeholder="Password"
          className="w-full mb-6 px-4 py-3 rounded bg-white/10 text-white placeholder-gray-300 outline-none focus:ring-2 focus:ring-red-600"
        />

        <button className="w-full bg-red-600 hover:bg-red-700 text-white py-3 rounded font-semibold transition">
          Login
        </button>

        <p className="text-gray-300 text-sm mt-4 text-center">
          New here?{" "}
          <span className="text-red-500 cursor-pointer">Create account</span>
        </p>
      </div>
    </div>
  );
}
